package com.sunnygro.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class TextToSpeechPage {

    private Page page;

    private Locator textArea;
    private Locator convertButton;

    public TextToSpeechPage(Page page) {
        this.page = page;
        this.textArea = page.locator("textarea");
        this.convertButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Speak"));
    }

    public void open() {
        page.navigate("https://mirecord-poc.vercel.app/");
    }

    public void enterText(String text) {
        textArea.fill(text);
    }

    public void clickConvertButton() {
        convertButton.click();
    }

    public boolean isSpeaking() {
        return (boolean) page.evaluate(
                "() => window.speechSynthesis.speaking");
    }

    public boolean hasPendingSpeech() {
        return (boolean) page.evaluate(
                "() => window.speechSynthesis.pending");
    }

}
