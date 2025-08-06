package com.telusko.SpringBootWeb1;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home(){
       System.out.println("home method called"); 
        return "index";
    }

    @RequestMapping("addAlien")

    //USING SERVLET WAY TO ACCEPT THE VALUES    //PASSING THE SESSION OBJECT HERE
    //public String add(HttpServletRequest req, HttpSession session){
//    public String add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, HttpSession session){
//    public String add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, Model model){
//    public ModelAndView add(@RequestParam("aid") int aid,@RequestParam("aname") String aname, ModelAndView mv){
//    public String add(@ModelAttribute Alien alien){
    public String add(Alien alien){






        //GETTING VALUE
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));

//        int result = num1 + num2;

//        Alien alien = new Alien();
//        alien.setAid(aid);
//        alien.setAname(aname);


        //SENDING DATA TOR RESULT PAGE
        //WE HAVE TO PUT DATA IN SESSIONS
        //WHAT ARE SESSIONS?
        //ANS : WHEN WE HAVE MULTIPLE PAGES AND WANT TO MAINTAIN THIS DATA BETWEEN THE PAGES

       //ADDING DATA INTO SESSION OBJECT
//        session.setAttribute("result", result);
//        model.addAttribute("result", result);
//        mv.addObject("alien", alien);
//        mv.setViewName("result");

//        return "result";
        return "result";

    }
}
