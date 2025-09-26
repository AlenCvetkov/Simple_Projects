package com.example.something;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebSomething {

    //he is going to index.html
    @GetMapping("/")
    public String home(){
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam int num1,
                            @RequestParam int num2,
                            @RequestParam String op,
                            Model model){
        int result=0;

        switch (op){
            case "add": result=num1 + num2; break;
            case "sub": result=num1 - num2; break;
            case "mul": result=num1 * num2; break;
            case "div": result=num1/num2; break;
        }

        model.addAttribute("result", result);
        return "index";

    }

}
