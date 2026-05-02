-- Datos de prueba para el Sistema de Inventario de Biblioteca.
-- Idempotente: si el ISBN ya existe, no se inserta.

INSERT INTO libros (titulo, autor, isbn, editorial, genero, precio, stock, anio_publicacion, paginas, disponible, descripcion) VALUES
    ('Cien años de soledad',          'Gabriel García Márquez', '978-0307474728', 'Sudamericana',     'Novela',     45000.00, 12, 1967, 471, true,  'Obra cumbre del realismo mágico latinoamericano.'),
    ('El amor en los tiempos del cólera','Gabriel García Márquez', '978-0307389732', 'Oveja Negra',      'Novela',     38500.00,  8, 1985, 348, true,  'Historia de un amor que perdura más de cinco décadas.'),
    ('Crónica de una muerte anunciada','Gabriel García Márquez', '978-1400034956', 'La Oveja Negra',   'Novela',     32000.00, 15, 1981, 122, true,  'Novela breve sobre el honor y el destino.'),
    ('Don Quijote de la Mancha',      'Miguel de Cervantes',    '978-8424116279', 'Real Academia',    'Novela',     52000.00,  5, 1605, 863, true,  'La gran novela de la lengua española.'),
    ('Breve historia del tiempo',     'Stephen Hawking',        '978-0553380163', 'Crítica',          'Ciencia',    55000.00,  6, 1988, 256, true,  'Del Big Bang a los agujeros negros.'),
    ('El universo en una cáscara de nuez','Stephen Hawking',     '978-0553802023', 'Crítica',          'Ciencia',    60000.00,  4, 2001, 224, true,  'Continuación divulgativa sobre cosmología.'),
    ('Sapiens: De animales a dioses', 'Yuval Noah Harari',      '978-0062316097', 'Debate',           'Historia',   48000.00, 10, 2011, 496, true,  'Una breve historia de la humanidad.'),
    ('Homo Deus',                     'Yuval Noah Harari',      '978-0062464347', 'Debate',           'Historia',   52000.00,  7, 2015, 464, true,  'El futuro de la humanidad.'),
    ('Clean Code',                    'Robert C. Martin',       '978-0132350884', 'Prentice Hall',    'Tecnología', 75000.00,  9, 2008, 464, true,  'Manual de buenas prácticas para escribir código limpio.'),
    ('The Pragmatic Programmer',      'Andy Hunt',              '978-0135957059', 'Addison-Wesley',   'Tecnología', 68000.00,  3, 1999, 352, true,  'Clásico de la ingeniería de software pragmática.'),
    ('Rayuela',                       'Julio Cortázar',         '978-8437604572', 'Cátedra',          'Novela',     41000.00,  6, 1963, 736, false, 'Novela contraconvencional con múltiples lecturas posibles.'),
    ('Una breve historia de Colombia','Jorge Orlando Melo',     '978-9588249186', 'Crítica',          'Historia',   36000.00,  4, 2017, 320, true,  'Síntesis del proceso histórico colombiano.')
ON CONFLICT (isbn) DO NOTHING;
