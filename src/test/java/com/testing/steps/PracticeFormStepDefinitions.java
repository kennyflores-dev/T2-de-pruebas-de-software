package com.testing.steps;

import com.testing.page.PracticeFormStep;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;
public class PracticeFormStepDefinitions {
    @Managed
    WebDriver driver;

   @Before
   public  void setup(){
       WebDriverManager.chromedriver().setup();
   }
    @Steps
    PracticeFormStep formPage;

    @Given("el usuario navega en la pagina DEMOQOA")
    public void frmabrir() {
        formPage.openPage();
    }

    @When("completa el campo  Name con {string}")
    public void name(String nombre) {
        formPage.enterFirstName(nombre);
    }

    @And("completa el campo apellido con {string}")
    public void apelldio(String apellido) {
        formPage.enterLastName(apellido);
    }

    @And("completa el campo Email con {string}")
    public void emailcompleto(String email) {
        formPage.enterEmail(email);
    }

    @And("completa el campo genero con {string}")
    public void genero(String gender) {
        formPage.selectGender(gender);
    }

    @And("completa el campo numro con {string}")
    public void numero(String mobile) {
        formPage.enterMobile(mobile);
    }

    @And("selecciona el hobbie {string}")
    public void huby(String hobby) {
        formPage.selectHobby(hobby);
    }

    @And("completa el campo Current Address con {string}")
    public void email(String address) {
        formPage.enterAddress(address);
    }

    @And("click en submit")
    public void click() {
        formPage.clickSubmit();
    }

    @Then("el formulario debe mostrar el mensaje de registro exitoso")
    public void modal() {
        String title = formPage.getModalTitle();
        assertEquals("Thanks for submitting the form", title,
                "El título del modal no coincide");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}


