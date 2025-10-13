ALTER TABLE seance
    ADD room_id integer;

ALTER TABLE seance
    ADD CONSTRAINT fk_seance_room FOREIGN KEY (room_id)
        REFERENCES room (id);

update seance
set room_id = x.id
    from (select *
      from room) as x
where room = x.name;
