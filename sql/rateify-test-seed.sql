use rateify;


/* Lookup Table Data */
insert into `audit_action` (name) values
	("EDIT"),
    ("DELETE");

insert into `tag` (name) values
	("dreamy"),
    ("energetic"),
    ("meloncholic"),
    ("danceable"),
    ("bouncy");


/* Object Table Data */
insert into `user` (username, password_hash, first_name, last_name, email, isAdmin) values
	("owenladd", "a;sdlkfja;lsdkfj;lkadsjf", "Owen", "Ribera", "owenribera@gmail.com", 1),
    ("tuck", "aa;sjkgna;fkbsiojnfcmkva;rejh", "Tucker", null, "tuckerdeaton@yahoo.com", 1),
    ("abdul", "eafhjga;lmdksvajfirojfga;ojf", "Abdul", "Sadat", "sadatabdulsamad@yahoo.com", 1),
    ("anonymous", "a;sdjfa;sjndfad;nf", null, null, "anon@gmail.com", 0);

insert into `music` (title, artist, album, genre, released, spotify_uri) values
	("Name Your Price", "Maddie Jay", "I Can Change Your Mind", "pop", "2025-01-10", "spotify:track:5LT5ZinH0Ac1QqHq4SFTvH");

insert into `review` (user_id, music_id, message, posted_on, rating) values
	(1, 1, "Great song about yearning and how it can lead us to give up too much of ourselves in the pursuit of love.", "2025-06-01 14:22:36", 4);
    
insert into `audit` (audit_action_id, user_id, review_id, message, audited_on) values
	(1, 1, 1, "Great song about yearn-", "2025-06-01 14:27:22");
    
    
/* Bridge Table Data */
insert into `like` (user_id, review_id, liked_at) values
	(2, 1, "2025-06-02 01:01:01"),
    (3, 1, "2025-06-01 15:47:12");
    
insert into `review_tag` (review_id, tag_id) values
	(1, 3),
    (1, 5);
    

/* Queries */
select m.artist, u.username, r.rating
from `review` r
left join `user` u on r.user_id = u.user_id
left join `music` m on r.music_id = m.music_id;

select *
from `user` u
right join `like` l on u.user_id = l.user_id;
	

