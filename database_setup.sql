--
-- PostgreSQL database dump
--

\restrict r2KvnH1bwPXiF89OKSAinLRSYEmZqbpxsJEX8dSMLhkAH4DNjN0D3BoVuHd9aFJ

-- Dumped from database version 18.0
-- Dumped by pg_dump version 18.0

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: players; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.players (
    player_name character varying(50) NOT NULL,
    score integer NOT NULL,
    "character" character varying NOT NULL
);


ALTER TABLE public.players OWNER TO postgres;

--
-- Data for Name: players; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.players (player_name, score, "character") FROM stdin;
Oana	1270	Cleo
Coco	1486	Leo
Andreeeeea	1370	Cleo
Alex	820	Leo
calin	0	Leo
Alina	540	Leo
Cristi	2236	Cleo
razvi	1896	Leo
ami	0	Cleo
\.


--
-- Name: players players_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.players
    ADD CONSTRAINT players_pkey PRIMARY KEY (player_name);


--
-- PostgreSQL database dump complete
--

\unrestrict r2KvnH1bwPXiF89OKSAinLRSYEmZqbpxsJEX8dSMLhkAH4DNjN0D3BoVuHd9aFJ

