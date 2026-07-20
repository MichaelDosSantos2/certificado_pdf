package controller;


import java.io.File;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Actualizacion;
import model.TipoCertificado;
import service.PdfService;

import java.util.List;
import service.ExcelService;
public class ActualizacionController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtDni;
    @FXML private TextField txtProvincia;
    @FXML private TextField txtDia;

    @FXML private TextField txtInstitucion;
    @FXML private TextField txtPerfeccionamiento;
    @FXML private TextField txtDuracion;
    @FXML private TextField txtSerie;
    @FXML private TextField txtNumero;
    @FXML private TextField txtCfp;
    @FXML private TextField txtAnexo;
    @FXML private TextField txtEgreso;
    @FXML private TextField txtCiudad;

    @FXML private TextField txtAlosdias;
    @FXML private TextField txtDiasDelMes;
    @FXML private TextField txtAnio;
    @FXML private TextField txtFechadecertificado;
    @FXML private TextField txtCodigodecertificado;

    @FXML private Label lblTipo;
    @FXML private Label lblMensaje;
    @FXML private Label lblArchivo;
    @FXML private Label lblExcel;

    private TipoCertificado tipo;
    private File archivoExcel;

    private final PdfService pdfService = new PdfService();

    public void setTipoCertificado(TipoCertificado tipo) {
        this.tipo = tipo;

        if (lblTipo != null) {
            lblTipo.setText("Certificado: " + tipo.name());
        }
    }

    @FXML
    private void generarCertificado() {

        try {

            Actualizacion c = new Actualizacion();

            c.setNombre(txtNombre.getText());
            c.setDni(txtDni.getText());
            c.setProvincia(txtProvincia.getText());
            c.setDia(txtDia.getText());

            c.setInstitucion(txtInstitucion.getText());
            c.setPerfeccionamiento(txtPerfeccionamiento.getText());
            c.setDuracion(txtDuracion.getText());
            c.setSerie(txtSerie.getText());
            c.setNumero(txtNumero.getText());
            c.setCfp(txtCfp.getText());
            c.setAnexo(txtAnexo.getText());
            c.setEgreso(txtEgreso.getText());
            c.setCiudad(txtCiudad.getText());

            c.setAlosdias(txtAlosdias.getText());
            c.setDiasDelMes(txtDiasDelMes.getText());
            c.setAnio(txtAnio.getText());
            c.setFechadecertificado(txtFechadecertificado.getText());
            c.setCodigodecertificado(txtCodigodecertificado.getText());

            pdfService.generar(null, null, c, null, tipo);

            lblMensaje.setText("PDF generado correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void seleccionarExcel() {

        FileChooser chooser = new FileChooser();
        chooser.setTitle("Seleccionar archivo Excel");

        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Archivos Excel", "*.xlsx", "*.xls"));

        archivoExcel = chooser.showOpenDialog(
                lblMensaje.getScene().getWindow());

        if (archivoExcel != null) {
            lblArchivo.setText(archivoExcel.getName());

            if (lblExcel != null) {
                lblExcel.setText("Excel seleccionado");
            }
        }
    }

    @FXML
    private void generarDesdeExcel() {

        if (archivoExcel == null) {
            lblMensaje.setText("Seleccione un archivo Excel.");
            return;
        }

        try {

            ExcelService excelService = new ExcelService();

            List<Actualizacion> lista =
                    excelService.leerActualizacion(archivoExcel);

            for (Actualizacion c : lista) {

                pdfService.generar(
                        null,
                        null,
                        c,
                        null,
                        TipoCertificado.ACTUALIZACION);
            }

            lblMensaje.setText(
                    "Se generaron " + lista.size() + " certificados.");

        } catch (Exception e) {

            e.printStackTrace();
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    private void volverAlMenu() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/seleccion-view.fxml"));

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) lblTipo.getScene().getWindow();

            stage.setScene(scene);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}