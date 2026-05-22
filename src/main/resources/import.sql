INSERT INTO estudiante(
    estu_id,
    estu_nombre,
    estu_apellido,
    estu_genero,
    estu_fecha_nacimiento
)
VALUES(
    nextval('seq_estudiante'),
    'Carlos',
    'Tello',
    'Masculino',
    '2001-02-26'
);

INSERT INTO profesor(
    prof_id,
    prof_nombre,
    prof_apellido,
    prof_correo,
    prof_especialidad,
    prof_genero
)
VALUES(
    nextval('seq_profesor'),
    'Ana',
    'Morales',
    'ana.morales@uce.edu.ec',
    'Programación Avanzada',
    'Femenino'
);