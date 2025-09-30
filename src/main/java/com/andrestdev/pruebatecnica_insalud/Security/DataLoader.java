package com.andrestdev.pruebatecnica_insalud.Security;

import com.andrestdev.pruebatecnica_insalud.model.entities.*;
import com.andrestdev.pruebatecnica_insalud.model.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;


    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("🔧 =========================================");
        System.out.println("🔧 INICIANDO CREACIÓN DE USUARIOS DE PRUEBA");
        System.out.println("🔧 =========================================");

        // Crear ADMIN
        if (usuarioRepository.findByUsuario("admin").isEmpty()) {
            crearUsuarioAdmin();
        } else {
            System.out.println("⏭️  Usuario admin ya existe, omitiendo...");
        }

        // Crear MÉDICO
        if (usuarioRepository.findByUsuario("medico").isEmpty()) {
            crearUsuarioMedico();
        } else {
            System.out.println("⏭️  Usuario medico ya existe, omitiendo...");
        }

        // Crear PACIENTE
        if (usuarioRepository.findByUsuario("paciente").isEmpty()) {
            crearUsuarioPaciente();
        } else {
            System.out.println("⏭️  Usuario paciente ya existe, omitiendo...");
        }

        System.out.println("🎯 =========================================");
        System.out.println("🎯 CREACIÓN DE USUARIOS COMPLETADA");
        System.out.println("🎯 =========================================");
    }

    private void crearUsuarioAdmin() {
        try {
            // 1. Crear Persona
            Persona persona = new Persona();
            persona.setNombre("Administrador Principal");
            persona.setEmail("admin@hospital.com");
            persona.setEstado("AUTENTICADO");

            // 2. Crear Empleado (ADMIN)
            Empleado empleado = new Empleado();
            empleado.setEstado("AUTENTICADO");
            empleado.setRol(Rol.ADMIN);

            // 3. Crear Usuario
            Usuario usuario = new Usuario();
            usuario.setUsuario("admin");
            usuario.setContrasenia(passwordEncoder.encode("admin123"));

            // 🔄 Establecer relaciones bidireccionales
            usuario.setPersona(persona);
            empleado.setPersona(persona);
            persona.setUsuario(usuario);
            persona.setEmpleado(empleado);

            // Guardar
            personaRepository.save(persona);

            System.out.println("✅ ADMIN CREADO:");
            System.out.println("   👤 Usuario: admin");
            System.out.println("   🔑 Password: admin123");
            System.out.println("   📧 Email: admin@hospital.com");
            System.out.println("   🎯 Rol: ADMIN");
            System.out.println("   📋 Permisos: Acceso total al sistema");

        } catch (Exception e) {
            System.err.println("❌ Error creando usuario admin: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void crearUsuarioMedico() {
        try {
            // 1. Crear Persona
            Persona persona = new Persona();
            persona.setNombre("Dr. Carlos Rodríguez");
            persona.setEmail("medico@hospital.com");
            persona.setEstado("AUTENTICADO");

            // 2. Crear Empleado (MÉDICO)
            Empleado empleado = new Empleado();
            empleado.setEstado("AUTENTICADO");
            empleado.setRol(Rol.MEDICO);

            // 3. Crear Usuario
            Usuario usuario = new Usuario();
            usuario.setUsuario("medico");
            usuario.setContrasenia(passwordEncoder.encode("medico123"));

            // 🔄 Establecer relaciones bidireccionales
            usuario.setPersona(persona);
            empleado.setPersona(persona);
            persona.setUsuario(usuario);
            persona.setEmpleado(empleado);

            // Guardar
            personaRepository.save(persona);

            System.out.println("✅ MÉDICO CREADO:");
            System.out.println("   👤 Usuario: medico");
            System.out.println("   🔑 Password: medico123");
            System.out.println("   📧 Email: medico@hospital.com");
            System.out.println("   🎯 Rol: MEDICO");
            System.out.println("   📋 Permisos: Crear y modificar atenciones");

        } catch (Exception e) {
            System.err.println("❌ Error creando usuario médico: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void crearUsuarioPaciente() {
        try {
            // 1. Crear Persona
            Persona persona = new Persona();
            persona.setNombre("Ana García López");
            persona.setEmail("paciente@hospital.com");
            persona.setEstado("AUTENTICADO");

            // 2. Crear Paciente
            Paciente paciente = new Paciente();
            paciente.setEstado("AUTENTICADO");
            paciente.setRol(Rol.PACIENTE);

            // 3. Crear Usuario
            Usuario usuario = new Usuario();
            usuario.setUsuario("paciente");
            usuario.setContrasenia(passwordEncoder.encode("paciente123"));

            // 🔄 Establecer relaciones bidireccionales
            usuario.setPersona(persona);
            paciente.setPersona(persona);
            persona.setUsuario(usuario);
            persona.setPaciente(paciente);

            // Guardar
            personaRepository.save(persona);

            System.out.println("✅ PACIENTE CREADO:");
            System.out.println("   👤 Usuario: paciente");
            System.out.println("   🔑 Password: paciente123");
            System.out.println("   📧 Email: paciente@hospital.com");
            System.out.println("   🎯 Rol: PACIENTE");
            System.out.println("   📋 Permisos: Ver sus propias atenciones");

        } catch (Exception e) {
            System.err.println("❌ Error creando usuario paciente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}