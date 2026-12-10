DROP TABLE mascota CASCADE CONSTRAINTS;
DROP TABLE atencion CASCADE CONSTRAINT;

CREATE DATABASE IF NOT EXISTS  clinica_huellitas;
USE clinica_huellitas;

    CREATE TABLE mascota (
        id INT AUTO_INCREMENT PRIMARY KEY,
        nombre          VARCHAR(50) NOT NULL,
        especie         VARCHAR(50) NOT NULL,
        raza            VARCHAR(50) NOT NULL,
        edad            INT NOT NULL CHECK (edad BETWEEN 0 AND 30),
        nombre_dueno    VARCHAR(100) NOT NULL,
        telefono_dueno  VARCHAR(9) NOT NULL
    );

    CREATE TABLE atencion (
        codigo              VARCHAR(8) PRIMARY KEY,
        tipo_atencion       INT NOT NULL,
        fecha               DATE NOT NULL,
        veterinario         VARCHAR(100) NOT NULL,
        observaciones       TEXT NOT NULL,
        estado              ENUM('Registrada', 'En atencion', 'Finalizada', 'Cancelada') NOT NULL DEFAULT 'Registrada',
        costo_calculado     DECIMAL(10,2) NOT NULL,
        id_mascota          INT NOT NULL,
        motivo_consulta     VARCHAR(255) NULL,
        nivel_urgencia      ENUM('Bajo', 'Medio', 'Alto') NULL,
        tipo_vacuna         ENUM('Triple felina', 'Antirrabica', 'Sextuple') NULL,
        dosis_ml            DECIMAL(3,1) NULL,
        tamano_mascota      ENUM('Pequeño', 'Mediano', 'Grande') NULL,
        estado_pelaje       ENUM('Normal', 'Enredado', 'Muy enredado') NULL,

        CONSTRAINT fk_atencion_mascota FOREIGN KEY (id_mascota) REFERENCES mascota(id)
            ON DELETE RESTRICT /*impide eliminar una mascota que aun tenga una atencion registrada*/
            ON UPDATE CASCADE /*si la id llegara a cambiar se actualiza automaticamente*/
    );