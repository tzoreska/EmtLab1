CREATE TABLE country (
                         id SERIAL PRIMARY KEY,
                         name VARCHAR(255),
                         continent VARCHAR(255)
);

CREATE TABLE host (
                      id SERIAL PRIMARY KEY,
                      name VARCHAR(255),
                      surname VARCHAR(255),
                      country_id BIGINT,
                      CONSTRAINT fk_country
                          FOREIGN KEY(country_id)
                              REFERENCES country(id)
);

CREATE TABLE accommodation (
                               id SERIAL PRIMARY KEY,
                               name VARCHAR(255),
                               category VARCHAR(50),
                               host_id BIGINT,
                               num_rooms INT,
                               status VARCHAR(50),
                               CONSTRAINT fk_host
                                   FOREIGN KEY(host_id)
                                       REFERENCES host(id)
);