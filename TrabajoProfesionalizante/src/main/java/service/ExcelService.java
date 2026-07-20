package service;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import model.*;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

    public class ExcelService {

        public List<Certificado> leerCapacitacion(File archivo) throws Exception {

            List<Certificado> certificados = new ArrayList<>();

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook libro = new XSSFWorkbook(fis);

            Sheet hoja = libro.getSheetAt(0);

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {

                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }
//capacitacion
                Certificado certificado = new Certificado();

                certificado.setSerie(obtenerTexto(fila.getCell(0)));
                certificado.setIdentificador_1(obtenerTexto(fila.getCell(1)));
                certificado.setIdentificador_2(obtenerTexto(fila.getCell(2)));
                certificado.setIdentificador_3(obtenerTexto(fila.getCell(3)));
                certificado.setCfp_numero(obtenerTexto(fila.getCell(4)));
                certificado.setNombre(obtenerTexto(fila.getCell(5)));
                certificado.setDni(obtenerTexto(fila.getCell(6)));
                certificado.setProvincia(obtenerTexto(fila.getCell(7)));
                certificado.setFecha_nacimiento(obtenerTexto(fila.getCell(8)));
                certificado.setCurso(obtenerTexto(fila.getCell(9)));
                certificado.setArea(obtenerTexto(fila.getCell(10)));
                certificado.setAnexo(obtenerTexto(fila.getCell(11)));
                certificado.setDuracion_hs(obtenerTexto(fila.getCell(12)));
                certificado.setFecha_egreso(obtenerTexto(fila.getCell(13)));
                certificado.setLocalidad(obtenerTexto(fila.getCell(14)));
                certificado.setDia_emision(obtenerTexto(fila.getCell(15)));
                certificado.setMes_emision(obtenerTexto(fila.getCell(16)));
                certificado.setAnio_emision(obtenerTexto(fila.getCell(17)));

                certificados.add(certificado);
            }

            libro.close();
            fis.close();

            return certificados;
        }

        public List<Actualizacion> leerActualizacion(File archivo) throws Exception {

            List<Actualizacion> certificados = new ArrayList<>();

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook libro = new XSSFWorkbook(fis);

            Sheet hoja = libro.getSheetAt(0);

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {

                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }

                Actualizacion certificado = new Actualizacion();

                
                certificado.setDni(obtenerTexto(fila.getCell(0)));
                certificado.setNombre(obtenerTexto(fila.getCell(1)));
                certificado.setProvincia(obtenerTexto(fila.getCell(2)));
                certificado.setDia(obtenerTexto(fila.getCell(3)));

                
                certificado.setSerie(obtenerTexto(fila.getCell(4)));
                certificado.setNumero(obtenerTexto(fila.getCell(5)));
                certificado.setCfp(obtenerTexto(fila.getCell(6)));
                certificado.setInstitucion(obtenerTexto(fila.getCell(7)));
                certificado.setPerfeccionamiento(obtenerTexto(fila.getCell(8)));
                certificado.setDuracion(obtenerTexto(fila.getCell(9)));
                certificado.setAnexo(obtenerTexto(fila.getCell(10)));
                certificado.setEgreso(obtenerTexto(fila.getCell(11)));
                certificado.setCiudad(obtenerTexto(fila.getCell(12)));

                
                certificado.setAlosdias(obtenerTexto(fila.getCell(13)));
                certificado.setDiasDelMes(obtenerTexto(fila.getCell(14)));
                certificado.setAnio(obtenerTexto(fila.getCell(15)));
                certificado.setFechadecertificado(obtenerTexto(fila.getCell(16)));
                certificado.setCodigodecertificado(obtenerTexto(fila.getCell(17)));

                certificados.add(certificado);
            }

            libro.close();
            fis.close();

            return certificados;
        } 
        public List<Ministeriales> leerMinisteriales(File archivo) throws Exception {

            List<Ministeriales> certificados = new ArrayList<>();

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook libro = new XSSFWorkbook(fis);

            Sheet hoja = libro.getSheetAt(0);

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {

                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }
                Ministeriales certificado = new Ministeriales();

                certificado.setSerie(obtenerTexto(fila.getCell(0)));
                certificado.setNumeroCertificado(obtenerTexto(fila.getCell(1)));
                certificado.setCodigoCertificado(obtenerTexto(fila.getCell(2)));
                certificado.setAñoCertificado(obtenerTexto(fila.getCell(3)));
                certificado.setNumeroCentroFormacion(obtenerTexto(fila.getCell(4)));
                certificado.setAnexo(obtenerTexto(fila.getCell(5)));
                certificado.setNombre(obtenerTexto(fila.getCell(6)));
                certificado.setDni(obtenerTexto(fila.getCell(7)));
                certificado.setFechaNacimiento(obtenerTexto(fila.getCell(8)));
                certificado.setProvinciaNacimiento(obtenerTexto(fila.getCell(9)));
                certificado.setCiudad(obtenerTexto(fila.getCell(10)));
                certificado.setDia(obtenerTexto(fila.getCell(11)));
                certificado.setMes(obtenerTexto(fila.getCell(12)));
                certificado.setAño(obtenerTexto(fila.getCell(13)));
                certificado.setArea(obtenerTexto(fila.getCell(14)));
                certificado.setTipoCertificado(obtenerTexto(fila.getCell(15)));
                certificado.setHorasReloj(obtenerTexto(fila.getCell(16)));
                certificado.setFechaEgreso(obtenerTexto(fila.getCell(17)));

                certificados.add(certificado);
            }
                libro.close();
                
                fis.close();
            
            return certificados;
        }
       
        public List<Trayectoria> leerTrayectoria(File archivo) throws Exception {

            List<Trayectoria> certificados = new ArrayList<>();

            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook libro = new XSSFWorkbook(fis);

            Sheet hoja = libro.getSheetAt(0);

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {

                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }

                Trayectoria certificado = new Trayectoria();

                certificado.setNombre(obtenerTexto(fila.getCell(0)));
                certificado.setDni(obtenerTexto(fila.getCell(1)));
                certificado.setProvinciaNacimiento(obtenerTexto(fila.getCell(2)));
                certificado.setFechaNacimiento(obtenerTexto(fila.getCell(3)));

                certificado.setCapacitacionCursada(obtenerTexto(fila.getCell(4)));
                certificado.setCfpnumero(obtenerTexto(fila.getCell(5)));
                certificado.setCantidadHoras(obtenerTexto(fila.getCell(6)));
                certificado.setTrayectoFormativo(obtenerTexto(fila.getCell(7)));
                certificado.setFechaEgreso(obtenerTexto(fila.getCell(8)));
                certificado.setCiudadEgreso(obtenerTexto(fila.getCell(9)));

                certificado.setIdComponente1(obtenerTexto(fila.getCell(10)));
                certificado.setNumeroCarton1(obtenerTexto(fila.getCell(11)));
                certificado.setCapacitacion1(obtenerTexto(fila.getCell(12)));
                certificado.setHorasReloj1(obtenerTexto(fila.getCell(13)));

                certificado.setIdComponente2(obtenerTexto(fila.getCell(14)));
                certificado.setNumeroCarton2(obtenerTexto(fila.getCell(15)));
                certificado.setCapacitacion2(obtenerTexto(fila.getCell(16)));
                certificado.setHorasReloj2(obtenerTexto(fila.getCell(17)));

                certificado.setCargaHorariaAcumulada(obtenerTexto(fila.getCell(18)));

                certificado.setSerie(obtenerTexto(fila.getCell(19)));
                certificado.setNumero(obtenerTexto(fila.getCell(20)));
                certificado.setNumero2(obtenerTexto(fila.getCell(21)));
                certificado.setNumero3(obtenerTexto(fila.getCell(22)));

                certificado.setDiaCertificado(obtenerTexto(fila.getCell(23)));
                certificado.setMesCertificado(obtenerTexto(fila.getCell(24)));
                certificado.setAnioCertificado(obtenerTexto(fila.getCell(25)));

                certificados.add(certificado);
            }

            libro.close();
            fis.close();

            return certificados;
        }

    
    // =====================================================
    // MÉTODO AUXILIAR
    // =====================================================

    private String obtenerTexto(Cell celda) {

        if (celda == null) {
            return "";
        }

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(celda).trim();
        }

}