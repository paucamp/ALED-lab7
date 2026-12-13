package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;



/**
 * Servlet implementation class Alta
 */
@WebServlet("/alta")
public class Alta extends HttpServlet {

    private static final long serialVersionUID = 1L;

	@Override
    public void init() {
    	if(getServletContext().getAttribute("repo") == null )
    		getServletContext().setAttribute("repo", new PacienteRepository(getServletContext()));
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    InputStream file = getServletContext().getResourceAsStream("/alta.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = "", linea;
		while((linea = html.readLine()) != null)
			pagina += linea;
// 	    pagina = pagina.replace("<h2></h2>","<h2>ALtaD</h2>");
// 	    pagina.replace("DNI:","miDNI:");
	    

		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String dni = request.getParameter("dni");
               
        InputStream pagina = getServletContext().getResourceAsStream("/alta.html");
        InputStreamReader lector = new InputStreamReader(pagina);
        BufferedReader lineas = new BufferedReader(lector);
        
        String paginaAltaDinamica="", linea;
        
       while((linea = lineas.readLine())!= null)
    	   paginaAltaDinamica+=linea;
      
       PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
       Paciente p = repo.findByDni(dni);
       
       if (p!=null)
    	   paginaAltaDinamica = paginaAltaDinamica.replace("<h2></h2>", "<h2>El paciente ya existe</h2>");
       else { 
    	  Paciente p1 = new Paciente (nombre, apellidos, dni);
    	  repo.addPaciente(p1);
    	  paginaAltaDinamica = paginaAltaDinamica.replace("<h2></h2>", "<h2>El paciente ha sido añadido</h2>"); 
       }
       
       out.println(paginaAltaDinamica);
       out.close();
		
	}
}
