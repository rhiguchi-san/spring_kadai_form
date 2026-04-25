package com.example.springkadaiform.controller;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springkadaiform.form.ContactForm;

/* フォーム・確認画面への各リクエストに応じて、適切なビューを表示。
	バリデーション結果に応じて、表示内容を切り替える必要がある。
	バリデーションOK：確認画面を表示
	バリデーションNG：元のフォームへリダイレクト */

@Controller
public class ContactFormController {
	
	 @GetMapping("/contactform")
	    public String showForm(Model model) {
	        model.addAttribute("contactForm", new ContactForm());
	        return "contactFormView";
	    }
	

	    @PostMapping("/confirm")
	    public String confirm(
	            @Valid ContactForm contactForm,
	            BindingResult bindingResult,
	            Model model) {

	        if (bindingResult.hasErrors()) {
	            return "contactFormView";
	        }

	        model.addAttribute("contactForm", contactForm);
	        return "confirmView";
	    }
}
