package controller;

import java.awt.Desktop;
import java.io.File;
import java.nio.file.Path;
import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import model.Certificado;
import model.TipoCertificado;

import service.ExcelService;
import service.PdfService;





public class PdfController {
	
	@FXML
    private TextField txtSerie;
	
	@FXML
    private TextField txtIdentificador_1;
	
	@FXML
    private TextField txtIdentificador_2;
	
	@FXML
    private TextField txtIdentificador_3;
	
	@FXML
    private TextField txtCfp_numero;
	
	@FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDni;
    
    @FXML
    private TextField txtProvincia;
    
    @FXML
    private TextField txtFecha_nacimiento;

    @FXML
    private TextField txtCurso;
    
    @FXML
    private TextField txtArea;
    
    @FXML
    private TextField txtAnexo;

    @FXML
    private TextField txtDuracion_hs;
    
    @FXML
    private TextField txtFecha_egreso;
    
    @FXML
    private TextField txtLocalidad;
    
    @FXML
    private TextField txtDia_emision;
    
    @FXML
    private TextField txtMes_emision;
    
    @FXML
    private TextField txtAnio_emision;

    @FXML
    private Label lblArchivo;

    @FXML
    private Label lblMensaje;
    
    @FXML
    private Label lblTipo;

    private TipoCertificado tipo;
    
  /*Agrego estos atributos*/
    
    @FXML
    private Label lblExcel;

    private File archivoExcel;

    private List<Certificado> certificados;

    private ExcelService excelService =
            new ExcelService();
   
    /********************************************/
    
    
    

    public void setTipoCertificado(
            TipoCertificado tipo) {

        this.tipo = tipo;

        lblTipo.setText(
        		"Certificado: " + tipo.name());
    }

    @FXML
    private void generarCertificado() {

        try {

            Certificado c =
                    new Certificado();
            
            c.setSerie(
                    txtSerie.getText());
            
            c.setIdentificador_1(
                    txtIdentificador_1.getText());
            
            c.setIdentificador_2(
                    txtIdentificador_2.getText());
            
            c.setIdentificador_3(
                    txtIdentificador_3.getText());
            
            c.setCfp_numero(
                    txtCfp_numero.getText());
            
            c.setNombre(
                    txtNombre.getText());

            c.setDni(
                    txtDni.getText());

            c.setProvincia(
                    txtProvincia.getText());
            
            c.setFecha_nacimiento(
                    txtFecha_nacimiento.getText());

            c.setCurso(
                    txtCurso.getText());
            
            c.setArea(
                    txtArea.getText());
            
            c.setAnexo(
                    txtAnexo.getText());

            c.setDuracion_hs(
                    txtDuracion_hs.getText());
            
            c.setFecha_egreso(
                    txtFecha_egreso.getText());
            
            c.setLocalidad(
                    txtLocalidad.getText());
            
            c.setDia_emision(
                    txtDia_emision.getText());
            
            c.setMes_emision(
                    txtMes_emision.getText());
            
            c.setAnio_emision(
                    txtAnio_emision.getText());
            
            PdfService service =
                    new PdfService();

            service.generar(
                    c,null,null,null,
                    tipo);

            lblMensaje.setText(
                    "PDF generado");

        } catch (Exception e) {

            lblMensaje.setText(
                    e.getMessage());
        }
    }
    
    @FXML
    private void volverAlMenu() throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/seleccion-view.fxml"));
        Parent root = loader.load();
        
        Stage stage = (Stage) lblTipo.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
    
    
    
    
  /*Nuevo Metodo para seleccion de excel*/
    
    @FXML
    private void seleccionarExcel() {

        FileChooser chooser = new FileChooser();

        chooser.setTitle("Seleccionar archivo Excel");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Archivos Excel",
                        "*.xlsx",
                        "*.xls"));

        archivoExcel = chooser.showOpenDialog(
                txtSerie.getScene().getWindow());

        if (archivoExcel != null) {

            try {

                certificados =
                        excelService.leerCapacitacion(archivoExcel);

                lblExcel.setText(
                        archivoExcel.getName());

                lblMensaje.setText(
                        "Excel seleccionado correctamente");

            } catch (Exception e) {

                lblMensaje.setText(e.getMessage());
            }
        }
    }
    
    @FXML
    private void generarDesdeExcel() {

        if (archivoExcel == null) {

            lblMensaje.setText(
                    "Seleccione un Excel.");

            return;
        }

        try {

            PdfService pdfService =
                    new PdfService();

            Path ultimaRuta = null;

            for (Certificado c : certificados) {

                ultimaRuta =
                        pdfService.generar(
                                c,
                                null,
                                null,
                                null,
                                tipo);
            }

            if (ultimaRuta != null &&
                    Desktop.isDesktopSupported()) {

                Desktop.getDesktop().open(
                        ultimaRuta.getParent().toFile());
            }

            lblMensaje.setText(
                    certificados.size()
                            + " certificados generados.");

        } catch (Exception e) {

            lblMensaje.setText(e.getMessage());
        }
    

        try {
            // 1. leer Excel → lista de certificados
            List<Certificado> lista = excelService.leerCapacitacion(archivoExcel);

            PdfService pdfService = new PdfService();

            Path ultimaRuta = null;

            // 2. generar todos los PDFs
            for (Certificado c : lista) {
                ultimaRuta = pdfService.generar(c,null,null,null,tipo);
            }

            // 3. abrir carpeta UNA sola vez al final
            if (ultimaRuta != null && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(ultimaRuta.getParent().toFile());
            }


    	    } catch (Exception e) {

    	        lblMensaje.setText(e.getMessage());

    	    }

    	}

    /******************************/
    
    
    
    
    
    
    
}



