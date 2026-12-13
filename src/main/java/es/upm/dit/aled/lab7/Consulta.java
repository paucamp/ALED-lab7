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

@WebServlet("/consulta")

public class Consulta extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	protected void doGet (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream ficheroConsulta = getServletContext().getResourceAsStream("consulta.html");
		InputStreamReader lector = new InputStreamReader(ficheroConsulta);
		BufferedReader lineasHtml = new BufferedReader(lector);
		
		String paginaConsultaDinamica ="", linea;
		
		while ((linea=lineasHtml.readLine())!= null)
			paginaConsultaDinamica+=linea;
		
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		List<Paciente> pacientes= repo.getPacientes();
		String sustitucion = "";
		
		for (Paciente p: pacientes) {
			sustitucion+="<option value="+p.getDni()+">"+p.getNombre()+" "+p.getApellido()+"</option><br>";
		}
		
		paginaConsultaDinamica = paginaConsultaDinamica.replace("<option></option>", sustitucion);
//		paginaBajaDinamica = paginaBajaDinamica.replace("Baja", "Vajilla");

		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(paginaConsultaDinamica);
		out.close();
		
	}
	
	protected void doPost (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream ficheroConsulta = getServletContext().getResourceAsStream("consulta.html");
		InputStreamReader lector = new InputStreamReader(ficheroConsulta);
		BufferedReader lineasHtml = new BufferedReader(lector);
		
		String paginaConsulta = "", linea;
		while((linea=lineasHtml.readLine())!=null)
			paginaConsulta+=linea;
		
		String dni = request.getParameter("paciente");
		
		PacienteRepository repo = (PacienteRepository)getServletContext().getAttribute("repo");
		
		Paciente p = repo.findByDni(dni);
		if (p == null) {

			paginaConsulta=paginaConsulta.replace("<h2></h2>", "<h2>El paciente no se encuentra</h2>");
		}
		else {
			paginaConsulta=paginaConsulta.replace("<h2></h2>", "<h2>Paciente: "+p.getNombre()+" "+p.getApellido()+" DNI: "+p.getDni()+"</h2>");
		}
		
		String sustitucion = "";
		List<Paciente> pacientes = repo.getPacientes();
		
		for (Paciente p1: pacientes) {
			sustitucion+="<option value="+p1.getDni()+">"+p1.getNombre()+" "+p1.getApellido()+"</option><br>";
		}
		
		paginaConsulta= paginaConsulta.replace("<option></option>", sustitucion);
		
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(paginaConsulta);
		out.close();
		
	}
}
