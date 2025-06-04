drop database if exists rateify_test;
create database rateify_test;
use rateify_test;

/* Lookup Tables */
create table `audit_action` (
	audit_action_id int primary key auto_increment,
    name varchar(50)
);

create table `tag` (
	tag_id int primary key auto_increment,
    name varchar(20)
);


/* Object Tabels */
create table `user` (
	user_id int primary key auto_increment,
    spotify_id varchar(255) null,
    username varchar(255) unique not null,
    password_hash varchar(2048) not null,
    spotify_refresh_token varchar(255) null,
    first_name varchar(255) null,
    last_name varchar(255) null,
    email varchar(255) not null,
    phone varchar(20) null,
    isAdmin bit
);

create table `music` (
	music_id int primary key auto_increment,
    title varchar(255) null,
    album varchar(255) null,
    artist varchar(255) not null,
    genre varchar(255) null,
    released date not null,
    spotify_uri varchar(255) null unique
);


create table `review` (
	review_id int primary key auto_increment,
    user_id int not null,
    music_id int not null,
    rating int not null,
    message varchar(255) null,
    posted_on datetime not null,
    constraint fk_review_user
		foreign key (user_id)
        references `user` (user_id),
	constraint fk_review_music
		foreign key (music_id)
		references `music` (music_id)
	/* Set Constraint:  0 <= rating <= 5 */
);

create table `audit` (
	audit_id int primary key auto_increment,
    audit_action_id int not null,
    user_id int not null,
    review_id int not null,
    message varchar(255),
    audited_on datetime not null,
    constraint fk_audit_audit_action
		foreign key (audit_action_id)
        references `audit_action` (audit_action_id),
	constraint fk_audit_user
		foreign key (user_id)
        references `user` (user_id),
	constraint fk_audit_review
		foreign key (review_id)
        references `review` (review_id)
);


/* Bridge Tables */
create table `follower` (
	following_user_id int not null,
    followed_user_id int not null,
    followed_at datetime not null,
    constraint pk_following_followed
		primary key (following_user_id, followed_user_id),
	constraint fk_follower_following_user
		foreign key (following_user_id)
        references `user` (user_id),
	constraint fk_follower_following
		foreign key (followed_user_id)
        references `user` (user_id)
);

create table `like` (
	user_id int not null,
    review_id int not null,
    liked_at datetime not null,
    constraint pk_user_review
		primary key (user_id, review_id),
	constraint fk_user_id
		foreign key (user_id)
        references `user` (user_id),
	constraint fk_review_id
		foreign key (review_id)
        references `review` (review_id)
);

create table `review_tag` (
	review_id int not null,
    tag_id int not null,
    constraint pk_review_tag
		primary key (review_id, tag_id),
	constraint fk_review_tag_review
		foreign key (review_id)
		references `review` (review_id),
	constraint fk_review_tag_tag
		foreign key (tag_id)
        references `tag` (tag_id)
);


delimiter //
create procedure set_known_good_state()
begin

	delete from review_tag;
    delete from tag;
    alter table tag auto_increment = 1;
    delete from `like`;
    delete from follower;
    delete from audit;
    alter table audit auto_increment = 1;
    delete from audit_action;
    alter table audit_action auto_increment = 1;
    delete from review;
    alter table review auto_increment = 1;
    delete from music;
    alter table music auto_increment = 1;
    delete from `user`;
    alter table `user` auto_increment = 1;
    
    
    insert into `user` (username, password_hash, first_name, last_name, email, isAdmin) values
	("owenladd", "a;sdlkfja;lsdkfj;lkadsjf", "Owen", "Ribera", "owenribera@gmail.com", 1),
    ("tuck", "aa;sjkgna;fkbsiojnfcmkva;rejh", "Tucker", null, "tuckerdeaton@yahoo.com", 1),
    ("abdul", "eafhjga;lmdksvajfirojfga;ojf", "Abdul", "Sadat", "sadatabdulsamad@yahoo.com", 1),
    ("anonymous", "a;sdjfa;sjndfad;nf", null, null, "anon@gmail.com", 0);

	insert into `music` (title, artist, album, genre, released) values
		("Name Your Price", "Maddie Jay", "I Can Change Your Mind", "pop", "2025-01-10"),
		("No Love", "Eminem", "", "Hip Hop", "2012-01-10");

	insert into `review` (user_id, music_id, message, posted_on, rating) values
		(1, 1, "Great song about yearning and how it can lead us to give up too much of ourselves in the pursuit of love.", "2025-06-01 14:22:36", 4),
		(3, 1, "Solid song! Love it!", "2025-07-01 10:30:36", 3),
		(3, 2, "Emineeeem!", "2025-10-01 12:30:36", 5);

        insert into audit_action (`name`) values
        ('CREATE'),
        ('EDIT'),
        ('DELETE');

	insert into `audit` (audit_action_id, user_id, review_id, message, audited_on) values
		(1, 1, 1, "Great song about yearn-", "2025-06-01 14:27:22");
    
    insert into `like` (user_id, review_id, liked_at) values
		(1, 1, "2025-06-02 01:01:01"),
		(1, 2, "2025-06-02 01:01:01"),
		(2, 2, "2025-06-02 01:01:01"),
		(2, 3, "2025-06-02 01:01:01"),
		(3, 2, "2025-06-02 01:01:01"),
		(3, 1, "2025-06-01 15:47:12");
    
    
    insert into tag (`name`) values
		('calm'),
		('light'),
		('cozy');
    
	insert into review_tag (review_id, tag_id) values
		(2,3),
        (1,2);

 end //
 
 delimiter ;
    
select * from audit;
select * from review;
select * from music;
select * from tag;
select * from review_tag;
select * from user;
select * from `like`;
select user_id, review_id, liked_at from `like` where review_id = 2;

-- delete r from review r
-- inner join music m on r.music_id = m.music_id
-- where m.music_id = 1;

-- delete l from `like` l 
--         inner join (
--         select r.review_id from review r
--         inner join user u on r.user_id = u.user_id
--         where u.user_id = 3
--         ) c on l.review_id = c.review_id;

-- delete l from `like` l 
-- inner join review r on r.review_id = l.review_id 
-- inner join user u on u.user_id = l.user_id
-- where u.user_id = 2;
-- delete from user where user_id = 4;

-- select t.tag_id, t.name from tag t
-- inner join review_tag tg on tg.tag_id = t.tag_id 
-- inner join review r on tg.review_id = r.review_id;



-- select r.review_id, r.user_id, r.music_id, r.rating, r.message, r.posted_on
--                 from review r
--                 inner join user u on l.user_id = u.user_id 
--                 inner join `like` l on l.review_id = r.review_id
--                 where u.user_id = 3;