package ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = org.infnet.crudapp.CrudAppApplication.class)
class FuncionarioUITest {

    @LocalServerPort
    private int port;
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void deveCadastrarNovoFuncionarioPeloFormulario() {
        driver.get("http://localhost:" + port);

        WebElement inputNome = driver.findElement(By.id("cadastro__input-nome"));
        WebElement inputCargo = driver.findElement(By.id("cadastro__input-cargo"));
        WebElement inputSalario = driver.findElement(By.id("cadastro__input-salario"));

        WebElement botaoSalvar = driver.findElement(By.cssSelector(".cadastro__botao--enviar"));

        inputNome.sendKeys("Robô Selenium");
        inputCargo.sendKeys("Testador Automatizado");
        inputSalario.sendKeys("10500.00");

        botaoSalvar.click();

        WebElement mensagemDiv = driver.findElement(By.id("mensagem"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(d -> !mensagemDiv.getText().isEmpty());

        String textoMensagem = mensagemDiv.getText();

        System.out.println("Mensagem: " + textoMensagem);

        assertTrue(textoMensagem.toLowerCase().contains("salvo com sucesso"));
    }


    @Test
    void deveListarFuncionariosNaTabelaAoCarregarAPagina() {
        driver.get("http://localhost:" + port);

        WebElement botaoListar = driver.findElement(By.cssSelector(".busca__botao--listar"));
        botaoListar.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.not(
                ExpectedConditions.attributeContains(By.id("tabela-funcionarios"), "class", "tabela--oculta")
        ));

        WebElement tabela = driver.findElement(By.id("tabela-funcionarios"));
        boolean estaOculta = tabela.getAttribute("class").contains("tabela--oculta");

        assertFalse(estaOculta);
    }

    @Test
    void deveEditarUmFuncionarioComSucesso() {
        driver.get("http://localhost:" + port);

        WebElement botaoListar = driver.findElement(By.cssSelector(".busca__botao--listar"));
        botaoListar.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(d -> !driver.findElements(By.cssSelector(".tabela__linha")).isEmpty());

        WebElement botaoEditar = driver.findElement(By.cssSelector("#tabela__corpo tr:first-child button"));
        botaoEditar.click();

        WebElement inputId = driver.findElement(By.id("cadastro__input-id"));
        wait.until(d -> !inputId.getAttribute("value").isEmpty());

        WebElement inputNome = driver.findElement(By.id("cadastro__input-nome"));
        inputNome.clear();
        inputNome.sendKeys("Nome Editado Pelo Selenium");

        WebElement botaoSalvar = driver.findElement(By.cssSelector(".cadastro__botao--enviar"));
        botaoSalvar.click();

        WebElement mensagemDiv = driver.findElement(By.id("mensagem"));
        wait.until(d -> !mensagemDiv.getText().isEmpty());

        String textoMensagem = mensagemDiv.getText().toLowerCase();
        assertTrue(textoMensagem.contains("salvo com sucesso"));
    }

    @Test
    void deveExcluirUmFuncionarioEConfirmarOAlerta() {
        driver.get("http://localhost:" + port);

        WebElement botaoListar = driver.findElement(By.cssSelector(".busca__botao--listar"));
        botaoListar.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(d -> !driver.findElements(By.cssSelector(".tabela__linha")).isEmpty());

        WebElement botaoExcluir = driver.findElement(By.xpath("//tbody[@id='tabela__corpo']/tr[1]//button[text()='Excluir']"));
        botaoExcluir.click();

        WebElement mensagemDiv = driver.findElement(By.id("mensagem"));
        wait.until(d -> !mensagemDiv.getText().isEmpty());
        String textoMensagem = mensagemDiv.getText().toLowerCase();
        assertTrue(textoMensagem.contains("excluído"));
    }
}
