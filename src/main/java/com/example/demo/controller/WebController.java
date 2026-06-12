package com.example.demo.controller;
import com.example.demo.entidad.DetalleMenu;
import com.example.demo.entidad.Resena;
import com.example.demo.repositorio.DetalleMenuRepository;
import com.example.demo.repositorio.ResenaRepository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.entidad.Visita;
import com.example.demo.repositorio.VisitaRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @Autowired
    private VisitaRepository visitaRepository;

    @Autowired
    private ResenaRepository resenaRepository;

    @Autowired
    private DetalleMenuRepository detalleMenuRepository;

    // Página inicial (la del botón Entrar)
    @GetMapping("/")
    public String portada() {
        return "portada";
    }

    // Página principal de la cafetería
    @GetMapping("/inicio")
    public String inicio() {
        return "index";
    }

    @GetMapping("/resenas")
    public String resenas(Model model) {

        model.addAttribute("resenas",
                resenaRepository.findAll());

        return "resenas";
    }

    // Registrar visita y entrar
    @GetMapping("/entrar")
    public String entrar(
            HttpServletRequest request,
            HttpServletResponse response) {

        String visitanteId = null;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("visitante_id".equals(c.getName())) {
                    visitanteId = c.getValue();
                    break;
                }
            }
        }

        if (visitanteId == null) {

            visitanteId = UUID.randomUUID().toString();

            Cookie cookie = new Cookie("visitante_id", visitanteId);

            cookie.setMaxAge(60 * 60 * 24 * 365);
            cookie.setPath("/");

            response.addCookie(cookie);
        }

        Visita visita = new Visita();

        visita.setVisitanteId(visitanteId);
        visita.setFechaIngreso(LocalDateTime.now());
        visita.setDispositivo(request.getHeader("User-Agent"));

        visitaRepository.save(visita);

        return "redirect:/inicio";
    }

    @GetMapping("/calificar-resena/{idDetalle}")
    public String mostrarFormulario(
            @PathVariable Integer idDetalle,
            Model model) {

        model.addAttribute("idDetalle", idDetalle);

        return "calificacionresena";
    }

    @PostMapping("/guardar-resena")
    public String guardarResena(

            @RequestParam Integer idDetalle,

            @RequestParam Integer plato,

            @RequestParam Integer servicio) {

        DetalleMenu detalle = detalleMenuRepository.findById(idDetalle)
                .orElse(null);

        if (detalle == null) {
            return "redirect:/resenas";
        }
        Resena resena = new Resena();
        resena.setDetalleMenu(detalle);
        resena.setCalificacionPlato(plato);
        resena.setCalificacionServicio(servicio);
        resenaRepository.save(resena);
        return "redirect:/resenas";
    }
}