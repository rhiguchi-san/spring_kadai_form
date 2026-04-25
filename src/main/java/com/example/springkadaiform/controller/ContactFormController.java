package com.example.springkadaiform.controller;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

/* フォーム・確認画面への各リクエストに応じて、適切なビューを表示。
	バリデーション結果に応じて、表示内容を切り替える必要がある。
	バリデーションOK：確認画面を表示
	バリデーションNG：元のフォームへリダイレクト */

@Controller
public class ContactFormController {
	
	 @GetMapping("/form")
	    public String showForm(Model model) {
	        // リダイレクト後に contactForm がなければ新規作成
	        if (!model.containsAttribute("contactForm")) {
	            model.addAttribute("contactForm", new ContactForm());
	        }
	        return "contactFormView";
	    }

	    @PostMapping("/confirm")
	    public String confirm(
	            @Valid ContactForm contactForm,
	            BindingResult bindingResult,
	            RedirectAttributes redirectAttributes,
	            Model model) {

	        // バリデーションNG
	        if (bindingResult.hasErrors()) {

	            // エラー情報を引き継ぐ（超重要）
	            redirectAttributes.addFlashAttribute(
	                    "org.springframework.validation.BindingResult.contactForm",
	                    bindingResult);

	            // 入力内容を保持
	            redirectAttributes.addFlashAttribute("contactForm", contactForm);

	            // /form にリダイレクト
	            return "redirect:/form";
	        }

	        // OKなら確認画面
	        model.addAttribute("contactForm", contactForm);
	        return "confirmView";
	    }
}
