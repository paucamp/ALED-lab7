package es.upm.dit.aled.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/baja")

public class Baja extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	protected void doGet (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream fichero = getServletContext().getResourceAsStream("baja.html");
		InputStreamReader lector = new InputStreamReader(fichero);
		BufferedReader lineas = new BufferedReader(lector);
		
		String paginaBajaDinamica ="", linea;
		
		while ((linea=lineas.readLine())!= null)
			paginaBajaDinamica+=linea;
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		List<Paciente> pacientes= repo.getPacientes();
		String sustitucion = "";
		
		for (Paciente p: pacientes) {
			sustitucion+="<option value="+p.getDni()+">"+p.getNombre()+" "+p.getApellido()+"</option><br>";
		}
		
		paginaBajaDinamica = paginaBajaDinamica.replace("<option></option>", sustitucion);
//		paginaBajaDinamica = paginaBajaDinamica.replace("Baja", "Vajilla");
		out.println(paginaBajaDinamica);
		out.close();
		
	}
	
	protected void doPost (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream ficheroBaja = getServletContext().getResourceAsStream("baja.html");
		InputStreamReader lector = new InputStreamReader(ficheroBaja);
		BufferedReader lineas = new BufferedReader(lector);
		
		String paginaBaja = "", linea;
		while((linea=lineas.readLine())!=null)
			paginaBaja+=linea;
		
		String dni = request.getParameter("paciente");
		
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		
		
		Paciente p = repo.findByDni(dni);
		if(p!=null) {
			repo.removePaciente(dni);
			paginaBaja=paginaBaja.replace("<h2></h2>", "<h2>Operación realizada con éxito</h2>");
		}
		else {
			paginaBaja=paginaBaja.replace("<h2></h2>", "<h2>Operación no realizada</h2>");
		}
		
		String sustitucion = "";
		List<Paciente> pacientes = repo.getPacientes();
		
		for (Paciente p1: pacientes) {
			sustitucion+="<option value="+p1.getDni()+">"+p1.getNombre()+" "+p1.getApellido()+"</option><br>";
		}
		
		paginaBaja= paginaBaja.replace("<option></option>", sustitucion);
		
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(paginaBaja);
		out.close();
		
	}
	//*  style='color: green; font: arial 10pt;´   style='color: red; font: arial 10pt;´ *//

}
