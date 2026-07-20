package service;

import java.io.InputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream.AppendMode;

import config.CoordenadasActualizacion;
import config.CoordenadasCapacitacion;
import config.CoordenadasMinisteriales;
import config.CoordenadasTrayectoria;
import model.*;
import util.PdfWriterUtil;

public class PdfService {

	public Path generar(
            Certificado certificado ,
            Ministeriales Ministeriales,
            Actualizacion actualizacion,
            Trayectoria trayectoria,
            TipoCertificado tipo)
            throws IOException {
		
		InputStream plantillaStream = getClass().getResourceAsStream(
		        "/pdf/" + tipo.getArchivoPdf());
		PDDocument document = PDDocument.load(plantillaStream);

        PDPage page =
                document.getPage(0);

        PDPageContentStream content =
                new PDPageContentStream(
                        document,
                        page,
                        AppendMode.APPEND,
                        true, true);

        switch (tipo) {

        case CAPACITACION:
        
        PdfWriterUtil.escribir(
                content,
                certificado.getSerie(),
                CoordenadasCapacitacion.SERIE_X,
                CoordenadasCapacitacion.SERIE_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_1(),
                CoordenadasCapacitacion.IDENTIFICADOR_1_X,
                CoordenadasCapacitacion.IDENTIFICADOR_1_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_2(),
                CoordenadasCapacitacion.IDENTIFICADOR_2_X,
                CoordenadasCapacitacion.IDENTIFICADOR_2_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getIdentificador_3(),
                CoordenadasCapacitacion.IDENTIFICADOR_3_X,
                CoordenadasCapacitacion.IDENTIFICADOR_3_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getCfp_numero(),
                CoordenadasCapacitacion.CFP_NUMERO_X,
                CoordenadasCapacitacion.CFP_NUMERO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getNombre(),
                CoordenadasCapacitacion.NOMBRE_X,
                CoordenadasCapacitacion.NOMBRE_Y,
                12);

        
        PdfWriterUtil.escribir(
                content,
                certificado.getDni(),
                CoordenadasCapacitacion.DNI_X,
                CoordenadasCapacitacion.DNI_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getProvincia(),
                CoordenadasCapacitacion.PROVINCIA_X,
                CoordenadasCapacitacion.PROVINCIA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFecha_nacimiento(),
                CoordenadasCapacitacion.FECHA_NACIMIENTO_X,
                CoordenadasCapacitacion.FECHA_NACIMIENTO_Y,
                12);

        PdfWriterUtil.escribir(
                content,
                certificado.getCurso(),
                CoordenadasCapacitacion.CURSO_X,
                CoordenadasCapacitacion.CURSO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getArea(),
                CoordenadasCapacitacion.AREA_X,
                CoordenadasCapacitacion.AREA_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnexo(),
                CoordenadasCapacitacion.ANEXO_X,
                CoordenadasCapacitacion.ANEXO_Y,
                12);
        
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDuracion_hs(),
                CoordenadasCapacitacion.DURACION_HS_X,
                CoordenadasCapacitacion.DURACION_HS_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getFecha_egreso(),
                CoordenadasCapacitacion.FECHA_EGRESO_X,
                CoordenadasCapacitacion.FECHA_EGRESO_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getLocalidad(),
                CoordenadasCapacitacion.LOCALIDAD_X,
                CoordenadasCapacitacion.LOCALIDAD_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getDia_emision(),
                CoordenadasCapacitacion.DIA_EMISION_X,
                CoordenadasCapacitacion.DIA_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getMes_emision(),
                CoordenadasCapacitacion.MES_EMISION_X,
                CoordenadasCapacitacion.MES_EMISION_Y,
                12);
        
        PdfWriterUtil.escribir(
                content,
                certificado.getAnio_emision(),
                CoordenadasCapacitacion.ANIO_EMISION_X,
                CoordenadasCapacitacion.ANIO_EMISION_Y,
                12);
        
        break;
        
        case ACTUALIZACION:

        	 PdfWriterUtil.escribir(
                     content,
                     actualizacion.getDni(),
                     CoordenadasActualizacion.DNI_X,
                     CoordenadasActualizacion.DNI_Y,
                     12);

             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getProvincia(),
                     CoordenadasActualizacion.PROVINCIA_X,
                     CoordenadasActualizacion.PROVINCIA_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getAlosdias(),
                     CoordenadasActualizacion.alosdias_X,
                     CoordenadasActualizacion.alosdias_Y,
                     12);

             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getFechadecertificado(),
                     CoordenadasActualizacion.fechadecertificado_X,
                     CoordenadasActualizacion.fechadecertificado_Y,
                     12);
             
             PdfWriterUtil.escribir(
             content,
             actualizacion.getCodigodecertificado(),
             CoordenadasActualizacion. codigodecertificado_X,
             CoordenadasActualizacion. codigodecertificado_Y,
             12);

             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getInstitucion(),
                     CoordenadasActualizacion.INSTITUCION_X,
                     CoordenadasActualizacion.INSTITUCION_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getSerie(),
                     CoordenadasActualizacion.serie_X,
                     CoordenadasActualizacion.serie_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getNumero(),
                     CoordenadasActualizacion.numero_X,
                     CoordenadasActualizacion.numero_Y,
                     12);
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getCfp(),
                     CoordenadasActualizacion.cfp_X,
                     CoordenadasActualizacion.cfp_Y,
                     15);
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getNombre(),
                     CoordenadasActualizacion.nombre_X,
                     CoordenadasActualizacion.nombre_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getDia(),
                     CoordenadasActualizacion.dia_X,
                     CoordenadasActualizacion.dia_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getPerfeccionamiento(),
                     CoordenadasActualizacion.perfeccionamiento_X,
                     CoordenadasActualizacion.perfeccionamiento_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getDuracion(),
                     CoordenadasActualizacion.duracion_X,
                     CoordenadasActualizacion.duracion_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getEgreso(),
                     CoordenadasActualizacion.egreso_X,
                     CoordenadasActualizacion.egreso_Y,
                     12);
             
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getAnexo(),
                     CoordenadasActualizacion.anexo_X,
                     CoordenadasActualizacion.anexo_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getCiudad(),
                     CoordenadasActualizacion.ciudad_X,
                     CoordenadasActualizacion.ciudad_Y,
                     12);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getDiasDelMes(),
                     CoordenadasActualizacion.diasDelMes_X,
                     CoordenadasActualizacion.diasDelMes_Y,
                     11);
             
             PdfWriterUtil.escribir(
                     content,
                     actualizacion.getAnio(),
                     CoordenadasActualizacion.anio_X,
                     CoordenadasActualizacion.anio_Y,
                     12);

             break;
            
        case MINISTERIALES:
        	PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getSerie(),
                    CoordenadasMinisteriales.SERIE_X,
                    CoordenadasMinisteriales.SERIE_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCertificado(),
                    CoordenadasMinisteriales.NCERTIFICADO_X,
                    CoordenadasMinisteriales.NCERTIFICADO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCodigoCertificado(),
                    CoordenadasMinisteriales.CCODIGO_X,
                    CoordenadasMinisteriales.CCODIGO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAñoCertificado(),
                    CoordenadasMinisteriales.AÑOCERT_X,
                    CoordenadasMinisteriales.AÑOCERT_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAnexo(),
                    CoordenadasMinisteriales.ANEXO_X,
                    CoordenadasMinisteriales.ANEXO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNumeroCentroFormacion(),
                    CoordenadasMinisteriales.NUMEROCENTRO_X,
                    CoordenadasMinisteriales.NUMEROCENTRO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getNombre(),
                    CoordenadasMinisteriales.NOMBRE_X,
                    CoordenadasMinisteriales.NOMBRE_Y,
                    12);
            
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDni(),
                    CoordenadasMinisteriales.DNI_X,
                    CoordenadasMinisteriales.DNI_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaNacimiento(),
                    CoordenadasMinisteriales.FNACIMIENTO_X,
                    CoordenadasMinisteriales.FNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getProvinciaNacimiento(),
                    CoordenadasMinisteriales.PNACIMIENTO_X,
                    CoordenadasMinisteriales.PNACIMIENTO_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getCiudad(),
                    CoordenadasMinisteriales.CIUDAD_X,
                    CoordenadasMinisteriales.CIUDAD_Y,
                    10);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getDia(),
                    CoordenadasMinisteriales.DIA_X,
                    CoordenadasMinisteriales.DIA_Y,
                    12);

            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getMes(),
                    CoordenadasMinisteriales.MES_X,
                    CoordenadasMinisteriales.MES_Y,
                    10);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getAño(),
                    CoordenadasMinisteriales.AÑO_X,
                    CoordenadasMinisteriales.AÑO_Y,
                    12);

           
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getArea(),
                    CoordenadasMinisteriales.AREA_X,
                    CoordenadasMinisteriales.AREA_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getTipoCertificado(),
                    CoordenadasMinisteriales.TCERTIFICADO_X,
                    CoordenadasMinisteriales.TCERTIFICADO_Y,
                    14);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getHorasReloj(),
                    CoordenadasMinisteriales.HRELOJ_X,
                    CoordenadasMinisteriales.HRELOJ_Y,
                    12);
            
            PdfWriterUtil.escribir(
                    content,
                    Ministeriales.getFechaEgreso(),
                    CoordenadasMinisteriales.FEGRESO_X,
                    CoordenadasMinisteriales.FEGRESO_Y,
                    12);
            break;
         
        case TRAYECTORIA:

        	 PdfWriterUtil.escribirExacto(content, trayectoria.getSerie(),
                     CoordenadasTrayectoria.SERIE_X,
                     CoordenadasTrayectoria.SERIE_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNumero(),
                     CoordenadasTrayectoria.NUMERO_X,
                     CoordenadasTrayectoria.NUMERO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNumero2(),
                     CoordenadasTrayectoria.NUMERO2_X,
                     CoordenadasTrayectoria.NUMERO2_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNumero3(),
                     CoordenadasTrayectoria.NUMERO3_X,
                     CoordenadasTrayectoria.NUMERO3_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNombre(),
                     CoordenadasTrayectoria.NOMBRE_X,
                     CoordenadasTrayectoria.NOMBRE_Y,
                     14);

             PdfWriterUtil.escribirExacto(content, trayectoria.getDni(),
                     CoordenadasTrayectoria.DNI_X,
                     CoordenadasTrayectoria.DNI_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getProvinciaNacimiento(),
                     CoordenadasTrayectoria.PROVINCIA_X,
                     CoordenadasTrayectoria.PROVINCIA_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getFechaNacimiento(),
                     CoordenadasTrayectoria.FECHA_NAC_X,
                     CoordenadasTrayectoria.FECHA_NAC_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCapacitacionCursada(),
                     CoordenadasTrayectoria.CAPACITACION_X,
                     CoordenadasTrayectoria.CAPACITACION_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCfpnumero(),
                     CoordenadasTrayectoria.CFPNUMERO_X,
                     CoordenadasTrayectoria.CFPNUMERO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCantidadHoras(),
                     CoordenadasTrayectoria.HORAS_X,
                     CoordenadasTrayectoria.HORAS_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getTrayectoFormativo(),
                     CoordenadasTrayectoria.TRAYECTO_X,
                     CoordenadasTrayectoria.TRAYECTO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getFechaEgreso(),
                     CoordenadasTrayectoria.FECHA_EGRESO_X,
                     CoordenadasTrayectoria.FECHA_EGRESO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCiudadEgreso(),
                     CoordenadasTrayectoria.CIUDAD_EGRESO_X,
                     CoordenadasTrayectoria.CIUDAD_EGRESO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getDiaCertificado(),
                     CoordenadasTrayectoria.DIA_X,
                     CoordenadasTrayectoria.DIA_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getMesCertificado(),
                     CoordenadasTrayectoria.MES_X,
                     CoordenadasTrayectoria.MES_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getAnioCertificado(),
                     CoordenadasTrayectoria.ANIO_X,
                     CoordenadasTrayectoria.ANIO_Y,
                     12);

             PdfWriterUtil.escribirExacto(content, trayectoria.getIdComponente1(),
                     CoordenadasTrayectoria.ID1_X,
                     CoordenadasTrayectoria.ID1_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCapacitacion1(),
                     CoordenadasTrayectoria.CAPACITACION1_X,
                     CoordenadasTrayectoria.CAPACITACION1_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getHorasReloj1(),
                     CoordenadasTrayectoria.HORAS1_X,
                     CoordenadasTrayectoria.HORAS1_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNumeroCarton1(),
                     CoordenadasTrayectoria.NUMERO_CARTON1_X,
                     CoordenadasTrayectoria.NUMERO_CARTON1_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getIdComponente2(),
                     CoordenadasTrayectoria.ID2_X,
                     CoordenadasTrayectoria.ID2_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCapacitacion2(),
                     CoordenadasTrayectoria.CAPACITACION2_X,
                     CoordenadasTrayectoria.CAPACITACION2_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getHorasReloj2(),
                     CoordenadasTrayectoria.HORAS2_X,
                     CoordenadasTrayectoria.HORAS2_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getNumeroCarton2(),
                     CoordenadasTrayectoria.NUMERO_CARTON2_X,
                     CoordenadasTrayectoria.NUMERO_CARTON2_Y,
                     10);

             PdfWriterUtil.escribirExacto(content, trayectoria.getCargaHorariaAcumulada(),
                     CoordenadasTrayectoria.CARGA_HORARIA_ACUMULADA_X,
                     CoordenadasTrayectoria.CARGA_HORARIA_ACUMULADA_Y,
                     10);

            break;
            
        }

        
        content.close();
        
        // Carpeta donde se guardarán los certificados
        Path carpetaSalida = Paths.get(
                System.getProperty("user.home"),
                "CertificadosCFP"
        );

        // Si no existe, la crea
        Files.createDirectories(carpetaSalida);

        // Fecha y hora para evitar nombres repetidos
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

        // Nombre del archivo
        
        String nombreArchivo ="";
        
        switch(tipo) {
        
        case ACTUALIZACION:
        	 nombreArchivo =
             "Certificado_" +
             actualizacion.getDni()
                        .replace(" ", "_") +
             "_" +
             LocalDateTime.now().format(formatter) +
             ".pdf";
        	break;
        case TRAYECTORIA:
        	 nombreArchivo =
             "Certificado_" +
             trayectoria.getDni()
                        .replace(" ", "_") +
             "_" +
             LocalDateTime.now().format(formatter) +
             ".pdf";
        	break;
        case CAPACITACION:
        	 nombreArchivo =
             "Certificado_" +
             certificado.getDni()
                        .replace(" ", "_") +
             "_" +
             LocalDateTime.now().format(formatter) +
             ".pdf";
        	break;
        case MINISTERIALES:
        	nombreArchivo =
            "Certificado_" +
            Ministeriales.getDni()
                       .replace(" ", "_") +
            "_" +
            LocalDateTime.now().format(formatter) +
            ".pdf";
        	break;
        }

        // Ruta completa
        Path archivoSalida =
                carpetaSalida.resolve(nombreArchivo);

        // Guardar PDF
        document.save(archivoSalida.toString());

        document.close();
        
        return archivoSalida;
	} 
    }
