create table flight_history.airline
(
    id uuid primary key default gen_random_uuid(),
    airline_name varchar(100) not null,
    country varchar(100) not null,
    iata_code char(5) not null,
    icao_code char(5) not null,
    total_flights integer not null
);

create table flight_history.flight_information
(
    id uuid default gen_random_uuid() not null,
    plane_type varchar(100) not null,
    airline_id uuid references flight_history.airline(id),
    flight_number varchar(10) not null,
    capacity integer not null,
    constraint pk_flight_information
        primary key (id),
    constraint fk_airline
        foreign key (airline_id)
            references flight_history.airline(id)
);

create table flight_history.flight_schedule
(
    id uuid primary key default gen_random_uuid(),
    flight_id uuid references flight_history.flight_information(id),
    departure_time timestamp not null,
    arrival_time timestamp not null,
    origin_airport_code char(5) not null,
    destination_airport_code char(5) not null
)