package modelo;
import java.sql.Date;
	public class Usuario {
		
		private String usuario_id;
	    private String nombre;
	    private String apellido;
	    private String email;
	    private Date fecha_nacimiento;
	    private String celular;
	    private String dni;
	    private String contrasena_hash;
	    private String rol; 

	    private String nombreCompleto; 
	    
	    public Usuario() {
	    }

		public Usuario(String usuario_id, String nombre, String apellido, String email, Date fecha_nacimiento,
				String celular, String dni, String contrasena_hash, String rol, String nombreCompleto) {
			
			this.usuario_id = usuario_id;
			this.nombre = nombre;
			this.apellido = apellido;
			this.email = email;
			this.fecha_nacimiento = fecha_nacimiento;
			this.celular = celular;
			this.dni = dni;
			this.contrasena_hash = contrasena_hash;
			this.rol = rol;
			this.nombreCompleto = nombreCompleto;
		}

		public String getUsuario_id() {
			return usuario_id;
		}

		public void setUsuario_id(String usuario_id) {
			this.usuario_id = usuario_id;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getApellido() {
			return apellido;
		}

		public void setApellido(String apellido) {
			this.apellido = apellido;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public Date getFecha_nacimiento() {
			return fecha_nacimiento;
		}

		public void setFecha_nacimiento(Date fecha_nacimiento) {
			this.fecha_nacimiento = fecha_nacimiento;
		}

		public String getCelular() {
			return celular;
		}

		public void setCelular(String celular) {
			this.celular = celular;
		}

		public String getDni() {
			return dni;
		}

		public void setDni(String dni) {
			this.dni = dni;
		}

		public String getContrasena_hash() {
			return contrasena_hash;
		}

		public void setContrasena_hash(String contrasena_hash) {
			this.contrasena_hash = contrasena_hash;
		}

		public String getRol() {
			return rol;
		}

		public void setRol(String rol) {
			this.rol = rol;
		}

		public String getNombreCompleto() {
			return nombreCompleto;
		}

		public void setNombreCompleto(String nombreCompleto) {
			this.nombreCompleto = nombreCompleto;
		}
		
	    
	    
}
