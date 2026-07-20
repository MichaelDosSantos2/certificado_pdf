package model;

public class Certificado {
	
	private String serie; 
	private String identificador_1;
	private String identificador_2;
	private String identificador_3;
	private String cfp_numero;
	private String nombre;
    private String dni;
    private String provincia;
    private String fecha_nacimiento;
    private String curso;
    private String area;
    private String anexo;
    private String duracion_hs;
    private String fecha_egreso;
    private String localidad;
    private String dia_emision;
    private String mes_emision;
    private String anio_emision;

    public Certificado() {
    }
    
	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getIdentificador_1() {
		return identificador_1;
	}

	public void setIdentificador_1(String identificador_1) {
		this.identificador_1 = identificador_1;
	}


	public String getIdentificador_2() {
		return identificador_2;
	}

	public void setIdentificador_2(String identificador_2) {
		this.identificador_2 = identificador_2;
	}

	public String getIdentificador_3() {
		return identificador_3;
	}


	public void setIdentificador_3(String identificador_3) {
		this.identificador_3 = identificador_3;
	}
	
	public String getCfp_numero() {
			return cfp_numero;
	}


	public void setCfp_numero(String cfp_numero) {
			this.cfp_numero = cfp_numero;
	}


	public String getNombre() {
    	return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(String fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getAnexo() {
		return anexo;
	}

	public void setAnexo(String anexo) {
		this.anexo = anexo;
	}

	public String getDuracion_hs() {
		return duracion_hs;
	}

	public void setDuracion_hs(String duracion_hs) {
		this.duracion_hs = duracion_hs;
	}

	public String getFecha_egreso() {
		return fecha_egreso;
	}

	public void setFecha_egreso(String fecha_egreso) {
		this.fecha_egreso = fecha_egreso;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getDia_emision() {
		return dia_emision;
	}

	public void setDia_emision(String dia_emision) {
		this.dia_emision = dia_emision;
	}

	public String getMes_emision() {
		return mes_emision;
	}

	public void setMes_emision(String mes_emision) {
		this.mes_emision = mes_emision;
	}

	public String getAnio_emision() {
		return anio_emision;
	}

	public void setAnio_emision(String anio_emision) {
		this.anio_emision = anio_emision;
	}

	
}