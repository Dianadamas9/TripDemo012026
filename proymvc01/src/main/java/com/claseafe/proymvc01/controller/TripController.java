package com.claseafe.proymvc01.controller;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.claseafe.proymvc01.model.Trip;
import com.claseafe.proymvc01.service.ITripService;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.claseafe.proymvc01.service.ICategoriaService;

@Controller
@RequestMapping("/trips")
public class TripController {
	
	@InitBinder
	public void initBinder(WebDataBinder webDataBinder) {

	    SimpleDateFormat dateFormat =
	            new SimpleDateFormat("dd-MM-yyyy");

	    webDataBinder.registerCustomEditor(
	            Date.class,
	            new CustomDateEditor(dateFormat, false)
	    );
	}

    @Autowired
    private ITripService tripService;
    
    @Autowired
    private ICategoriaService serviceCategorias;


    @GetMapping("/index")
    public String mostrarTabla(Model model) {
        List<Trip> lista = tripService.buscarTodos();
        model.addAttribute("trips", lista);
        return "tabla";
    }


    @GetMapping("/view/{id}")
    public String mostrarDetalle(@PathVariable("id") int idTrip, Model model) {

        Trip trip = tripService.buscarPorId(idTrip);
        model.addAttribute("trip", trip);

        return "detalle";
    }

    
    @GetMapping("/delete")
    public String eliminar(@RequestParam("id") int idTrip) {

        tripService.eliminar(idTrip);
        return "redirect:/trips/index";
    }
    
    @GetMapping("/create")
    public String crear(Model model) {

        model.addAttribute("trip", new Trip());
        model.addAttribute("categorias", serviceCategorias.buscarTodos());

        return "trips/formTrip";
    }
    
    @PostMapping("/save")
    public String guardar(
            Trip trip,
            BindingResult result,
            RedirectAttributes attributes) {

        if (result.hasErrors()) {
            return "trips/formTrip";
        }

        tripService.guardar(trip);

        attributes.addFlashAttribute("msg", "Trip guardado correctamente");

        return "redirect:/trips/index";
    }
    
    
    

}