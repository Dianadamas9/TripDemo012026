package com.claseafe.proymvc01.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ITripService;

@Controller
public class HomeController {
	
	@Autowired
	private ITripService tripService;

	@GetMapping("/")
	public String mostrarHome(Model model) {

	    List<Trip> lista = tripService.buscarTodos();

	    List<Trip> destacados = lista.stream()
	            .filter(t -> t.getDestacado() == 1)
	            .toList();

	    model.addAttribute("trips", destacados);
	    return "home";
	}

}