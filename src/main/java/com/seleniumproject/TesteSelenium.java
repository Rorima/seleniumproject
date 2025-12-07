package com.seleniumproject;

import java.time.Duration;
import java.util.Objects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TesteSelenium {
    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        String urlBase = "https://asicompany.com.br";
        driver.get(urlBase);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Testando o Quem Somos
        WebElement botaoQuemSomos = driver.findElement(
                By.cssSelector(
                    ".elementor-button.elementor-repeater-item-6661dd4.btn.btn_transparent"
                )
        );

        botaoQuemSomos.click();
        checarPagina(driver.getTitle(), driver.getCurrentUrl());
        driver.navigate().back();

        // Testando o Fale Conosco
        WebElement botaoFaleConosco = driver.findElement(
                By.cssSelector(
                        ".elementor-button.elementor-repeater-item-209014a.btn_inline_style"
                )
        );

        botaoFaleConosco.click();
        checarPagina(driver.getTitle(), driver.getCurrentUrl());
        driver.navigate().back();

        // Testando o Saiba Mais
        WebElement botaoSaibaMais = driver.findElement(
                By.cssSelector(
                        ".elementor-button.elementor-repeater-item-1de0613.btn"
                )
        );
        // Subindo a página até o botão aparecer
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", botaoSaibaMais);
        // Esperando até a animação estar completa
        wait.until(ExpectedConditions.elementToBeClickable(botaoSaibaMais));
        // Clicando pelo JS porque pelo metodo click() padrão não funciona
        js.executeScript("arguments[0].click();", botaoSaibaMais);
        checarPagina(driver.getTitle(), driver.getCurrentUrl());
        driver.navigate().back();

        // Testando o Fale Conosco no final da página
        WebElement botaoFaleConosco2 = driver.findElement(
                By.cssSelector(
                        ".elementor-button.elementor-repeater-item-0afe2cc.btn"
                )
        );
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", botaoFaleConosco2);
        // Clicando pelo JS porque pelo metodo click() padrão não funciona
        js.executeScript("arguments[0].click();", botaoFaleConosco2);
        checarPagina(driver.getTitle(), driver.getCurrentUrl());
        driver.navigate().back();

        driver.quit();

        System.out.println("Botões da página testados com sucesso!");
    }

    public static void checarPagina(String title, String url) {
        if (Objects.equals(title, "This Page Does Not Exist")) {
            System.out.println("Erro! A seguinte página não existe: " + url);
        } else {
            System.out.println("Sucesso: A seguinte página está funcional: " + url);
        }
    }
}
