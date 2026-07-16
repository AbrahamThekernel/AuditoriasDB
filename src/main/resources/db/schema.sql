-- ============================================================
-- Sistema de Auditoría de Igualdad Laboral y No Discriminación
-- Script de creación de base de datos y datos semilla
-- Motor: PostgreSQL 15+
-- ============================================================

CREATE DATABASE auditoria_igualdad;

-- Ejecutar después:
-- \c auditoria_igualdad


-- ---------- Catálogo de categorías ----------

CREATE TABLE categorias (
    id_categoria SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT
);


-- ---------- Empresas auditadas ----------

CREATE TABLE empresas (
    id_empresa SERIAL PRIMARY KEY,
    razon_social VARCHAR(150) NOT NULL,
    rfc VARCHAR(13) UNIQUE,
    sector VARCHAR(80),
    num_empleados INTEGER CHECK (num_empleados >= 0),
    contacto_email VARCHAR(120)
);


-- ---------- Auditores ----------

CREATE TABLE auditores (
    id_auditor SERIAL PRIMARY KEY,
    nombre_completo VARCHAR(150) NOT NULL,
    cedula_profesional VARCHAR(20),
    email VARCHAR(120) UNIQUE
);


-- ---------- Auditorías ----------

CREATE TABLE auditorias (
    id_auditoria SERIAL PRIMARY KEY,
    id_empresa INTEGER NOT NULL REFERENCES empresas(id_empresa),
    id_auditor INTEGER NOT NULL REFERENCES auditores(id_auditor),
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE,
    estatus VARCHAR(20) NOT NULL DEFAULT 'En proceso'
        CHECK (estatus IN ('En proceso','Concluida','Cancelada'))
);


-- ---------- Criterios de evaluación ----------

CREATE TABLE criterios (
    id_criterio SERIAL PRIMARY KEY,
    id_categoria INTEGER NOT NULL REFERENCES categorias(id_categoria),
    descripcion TEXT NOT NULL,
    peso NUMERIC(4,2) NOT NULL DEFAULT 1.00
        CHECK (peso >= 0 AND peso <= 1)
);


-- ---------- Evaluaciones ----------

CREATE TABLE evaluaciones (
    id_evaluacion SERIAL PRIMARY KEY,
    id_auditoria INTEGER NOT NULL 
        REFERENCES auditorias(id_auditoria) ON DELETE CASCADE,

    id_criterio INTEGER NOT NULL 
        REFERENCES criterios(id_criterio),

    cumplimiento VARCHAR(20) NOT NULL
        CHECK (cumplimiento IN ('Cumple','Parcial','No cumple')),

    observaciones TEXT,
    evidencia_ref VARCHAR(255),
    fecha_captura TIMESTAMP NOT NULL DEFAULT NOW(),

    UNIQUE(id_auditoria, id_criterio)
);


-- ---------- Hallazgos ----------

CREATE TABLE hallazgos (
    id_hallazgo SERIAL PRIMARY KEY,

    id_evaluacion INTEGER NOT NULL 
        REFERENCES evaluaciones(id_evaluacion) 
        ON DELETE CASCADE,

    tipo VARCHAR(30) NOT NULL
        CHECK (tipo IN ('No conformidad','Oportunidad de mejora')),

    nivel_riesgo VARCHAR(10) NOT NULL
        CHECK (nivel_riesgo IN ('Alto','Medio','Bajo')),

    descripcion TEXT NOT NULL
);


-- ---------- Planes de acción ----------

CREATE TABLE planes_accion (
    id_plan SERIAL PRIMARY KEY,

    id_hallazgo INTEGER NOT NULL
        REFERENCES hallazgos(id_hallazgo)
        ON DELETE CASCADE,

    responsable VARCHAR(120) NOT NULL,

    fecha_compromiso DATE,

    estatus VARCHAR(20) NOT NULL DEFAULT 'Pendiente'
        CHECK (estatus IN ('Pendiente','En proceso','Cerrado'))
);


-- ---------- Índices ----------

CREATE INDEX idx_evaluaciones_auditoria 
ON evaluaciones(id_auditoria);

CREATE INDEX idx_hallazgos_evaluacion 
ON hallazgos(id_evaluacion);

CREATE INDEX idx_planes_hallazgo 
ON planes_accion(id_hallazgo);



-- ============================================================
-- DATOS SEMILLA
-- ============================================================


INSERT INTO categorias(nombre, descripcion) VALUES
(
'Igualdad de género',
'Criterios relacionados con equidad de género en contratación, salarios y ascensos'
),
(
'No discriminación',
'Criterios sobre prevención de discriminación por origen, edad, discapacidad, religión, etc.'
),
(
'Accesibilidad',
'Condiciones físicas y de proceso que garantizan accesibilidad para personas con discapacidad'
),
(
'Conciliación vida-trabajo',
'Políticas de horarios flexibles, permisos y licencias'
),
(
'Clima laboral',
'Mecanismos de denuncia, prevención del hostigamiento y ambiente laboral'
);



INSERT INTO criterios(id_categoria, descripcion, peso) VALUES

(1,'Existe una política formal de igualdad salarial entre hombres y mujeres para el mismo puesto',1.00),

(1,'Los procesos de contratación y ascenso cuentan con criterios objetivos documentados',0.80),

(1,'Se cuenta con registro y seguimiento de la brecha salarial de género',0.70),

(2,'Existe un código de conducta que prohíbe explícitamente la discriminación',1.00),

(2,'El personal directivo ha recibido capacitación en no discriminación en el último año',0.80),

(2,'Existen mecanismos de denuncia anónima por discriminación',0.90),

(3,'Las instalaciones cuentan con accesos adaptados para personas con discapacidad',0.80),

(3,'Los procesos de reclutamiento incluyen formatos accesibles',0.60),

(4,'Existen políticas de horario flexible o trabajo remoto documentadas',0.70),

(4,'Se otorgan permisos de paternidad/maternidad por encima del mínimo legal',0.60),

(5,'Existe un protocolo de atención a quejas por hostigamiento y acoso laboral o sexual',1.00),

(5,'Se realiza al menos una medición de clima laboral al año',0.70);



INSERT INTO empresas
(razon_social, rfc, sector, num_empleados, contacto_email)
VALUES

(
'Manufacturas del Bajío S.A. de C.V.',
'MBA850101ABC',
'Manufactura',
320,
'rh@manufacturasbajio.mx'
),

(
'Servicios Digitales Guanajuato S.C.',
'SDG120305XYZ',
'Tecnología',
45,
'contacto@sdguanajuato.mx'
);



INSERT INTO auditores
(nombre_completo, cedula_profesional, email)
VALUES

(
'M.T.I. Eduardo Barrientos Avalos',
'12345678',
'jjbarrientos@utng.edu.mx'
),

(
'M.T.I. Anastacio Rodríguez García',
'87654321',
'tacho.rodriguez@utng.edu.mx'
);



INSERT INTO auditorias
(id_empresa, id_auditor, fecha_inicio, fecha_fin, estatus)
VALUES

(
1,
1,
'2026-06-01',
NULL,
'En proceso'
),

(
2,
2,
'2026-05-10',
'2026-05-28',
'Concluida'
);