drop database if exists rateify;
create database rateify;
use rateify;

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


