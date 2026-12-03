--
-- PostgreSQL database dump
--

\restrict i0tdrIj7keovwmdUiZSe8oWsRk7O5Ks8hyJgPaiqcGqkeuse8jtVuKFkOI8xxoA

-- Dumped from database version 18.6
-- Dumped by pg_dump version 18.6

-- Started on 2026-12-03 20:24:59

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
-- TOC entry 225 (class 1259 OID 16647)
-- Name: suk_detail_penjualan; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_detail_penjualan (
    id bigint NOT NULL,
    penjualan_id bigint NOT NULL,
    menu_id bigint NOT NULL,
    nama_minuman character varying(80) NOT NULL,
    ukuran character(1) NOT NULL,
    level_gula character varying(16) NOT NULL,
    level_es character varying(16) NOT NULL,
    jumlah integer NOT NULL,
    harga numeric(12,2) NOT NULL,
    gratis boolean DEFAULT false NOT NULL,
    CONSTRAINT suk_detail_penjualan_harga_check CHECK ((harga >= (0)::numeric)),
    CONSTRAINT suk_detail_penjualan_jumlah_check CHECK ((jumlah > 0)),
    CONSTRAINT suk_detail_penjualan_ukuran_check CHECK ((ukuran = ANY (ARRAY['T'::bpchar, 'M'::bpchar])))
);


ALTER TABLE public.suk_detail_penjualan OWNER TO postgres;

--
-- TOC entry 224 (class 1259 OID 16646)
-- Name: suk_detail_penjualan_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_detail_penjualan_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_detail_penjualan_id_seq OWNER TO postgres;

--
-- TOC entry 5086 (class 0 OID 0)
-- Dependencies: 224
-- Name: suk_detail_penjualan_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_detail_penjualan_id_seq OWNED BY public.suk_detail_penjualan.id;


--
-- TOC entry 221 (class 1259 OID 16602)
-- Name: suk_menu; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_menu (
    id bigint NOT NULL,
    nama character varying(80) NOT NULL,
    harga_tiny integer NOT NULL,
    harga_monster integer NOT NULL,
    stok integer DEFAULT 0 NOT NULL,
    CONSTRAINT suk_menu_harga_monster_check CHECK ((harga_monster >= 0)),
    CONSTRAINT suk_menu_harga_tiny_check CHECK ((harga_tiny >= 0)),
    CONSTRAINT suk_menu_stok_check CHECK ((stok >= 0))
);


ALTER TABLE public.suk_menu OWNER TO postgres;

--
-- TOC entry 220 (class 1259 OID 16601)
-- Name: suk_menu_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_menu_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_menu_id_seq OWNER TO postgres;

--
-- TOC entry 5087 (class 0 OID 0)
-- Dependencies: 220
-- Name: suk_menu_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_menu_id_seq OWNED BY public.suk_menu.id;


--
-- TOC entry 227 (class 1259 OID 16678)
-- Name: suk_payment_method; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_payment_method (
    id bigint NOT NULL,
    penjualan_id bigint NOT NULL,
    nama_metode character varying(32) NOT NULL,
    penyedia character varying(80) NOT NULL
);


ALTER TABLE public.suk_payment_method OWNER TO postgres;

--
-- TOC entry 226 (class 1259 OID 16677)
-- Name: suk_payment_method_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_payment_method_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_payment_method_id_seq OWNER TO postgres;

--
-- TOC entry 5088 (class 0 OID 0)
-- Dependencies: 226
-- Name: suk_payment_method_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_payment_method_id_seq OWNED BY public.suk_payment_method.id;


--
-- TOC entry 223 (class 1259 OID 16620)
-- Name: suk_penjualan; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_penjualan (
    id bigint NOT NULL,
    nomor_nota character varying(40) NOT NULL,
    waktu timestamp without time zone NOT NULL,
    nama_toko character varying(80) NOT NULL,
    lokasi_toko character varying(120) NOT NULL,
    alamat_toko character varying(180) NOT NULL,
    kasir character varying(80) NOT NULL,
    jenis_order character varying(24) NOT NULL,
    subtotal numeric(12,2) NOT NULL,
    pajak numeric(12,2) NOT NULL,
    pembulatan numeric(12,2) DEFAULT 0 NOT NULL,
    total numeric(12,2) NOT NULL,
    CONSTRAINT suk_penjualan_pajak_check CHECK ((pajak >= (0)::numeric)),
    CONSTRAINT suk_penjualan_subtotal_check CHECK ((subtotal >= (0)::numeric)),
    CONSTRAINT suk_penjualan_total_check CHECK ((total >= (0)::numeric))
);


ALTER TABLE public.suk_penjualan OWNER TO postgres;

--
-- TOC entry 222 (class 1259 OID 16619)
-- Name: suk_penjualan_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_penjualan_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_penjualan_id_seq OWNER TO postgres;

--
-- TOC entry 5089 (class 0 OID 0)
-- Dependencies: 222
-- Name: suk_penjualan_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_penjualan_id_seq OWNED BY public.suk_penjualan.id;


--
-- TOC entry 231 (class 1259 OID 16714)
-- Name: suk_penjualan_voucher; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_penjualan_voucher (
    id bigint NOT NULL,
    penjualan_id bigint NOT NULL,
    voucher_id bigint NOT NULL
);


ALTER TABLE public.suk_penjualan_voucher OWNER TO postgres;

--
-- TOC entry 230 (class 1259 OID 16713)
-- Name: suk_penjualan_voucher_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_penjualan_voucher_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_penjualan_voucher_id_seq OWNER TO postgres;

--
-- TOC entry 5090 (class 0 OID 0)
-- Dependencies: 230
-- Name: suk_penjualan_voucher_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_penjualan_voucher_id_seq OWNED BY public.suk_penjualan_voucher.id;


--
-- TOC entry 229 (class 1259 OID 16696)
-- Name: suk_voucher; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.suk_voucher (
    id bigint NOT NULL,
    kode character varying(32) NOT NULL,
    nama character varying(100) NOT NULL,
    menu_gratis_id bigint NOT NULL
);


ALTER TABLE public.suk_voucher OWNER TO postgres;

--
-- TOC entry 228 (class 1259 OID 16695)
-- Name: suk_voucher_id_seq; Type: SEQUENCE; Schema: public; Owner: postgres
--

CREATE SEQUENCE public.suk_voucher_id_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER SEQUENCE public.suk_voucher_id_seq OWNER TO postgres;

--
-- TOC entry 5091 (class 0 OID 0)
-- Dependencies: 228
-- Name: suk_voucher_id_seq; Type: SEQUENCE OWNED BY; Schema: public; Owner: postgres
--

ALTER SEQUENCE public.suk_voucher_id_seq OWNED BY public.suk_voucher.id;


--
-- TOC entry 4880 (class 2604 OID 16650)
-- Name: suk_detail_penjualan id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_detail_penjualan ALTER COLUMN id SET DEFAULT nextval('public.suk_detail_penjualan_id_seq'::regclass);


--
-- TOC entry 4876 (class 2604 OID 16605)
-- Name: suk_menu id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_menu ALTER COLUMN id SET DEFAULT nextval('public.suk_menu_id_seq'::regclass);


--
-- TOC entry 4882 (class 2604 OID 16681)
-- Name: suk_payment_method id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_payment_method ALTER COLUMN id SET DEFAULT nextval('public.suk_payment_method_id_seq'::regclass);


--
-- TOC entry 4878 (class 2604 OID 16623)
-- Name: suk_penjualan id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan ALTER COLUMN id SET DEFAULT nextval('public.suk_penjualan_id_seq'::regclass);


--
-- TOC entry 4884 (class 2604 OID 16717)
-- Name: suk_penjualan_voucher id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan_voucher ALTER COLUMN id SET DEFAULT nextval('public.suk_penjualan_voucher_id_seq'::regclass);


--
-- TOC entry 4883 (class 2604 OID 16699)
-- Name: suk_voucher id; Type: DEFAULT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_voucher ALTER COLUMN id SET DEFAULT nextval('public.suk_voucher_id_seq'::regclass);


--
-- TOC entry 5074 (class 0 OID 16647)
-- Dependencies: 225
-- Data for Name: suk_detail_penjualan; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_detail_penjualan (id, penjualan_id, menu_id, nama_minuman, ukuran, level_gula, level_es, jumlah, harga, gratis) FROM stdin;
1	1	18	Darmi Almond	M	No	Extra	5	25000.00	f
2	1	1	Darmi Plain	T	No	Extra	1	0.00	t
3	2	4	Darmi Cokelat	T	Extra	Extra	1	17000.00	f
4	2	1	Darmi Plain	T	Extra	Extra	1	0.00	t
5	3	12	Darmi Cadbury	M	Extra	Extra	3	25000.00	f
6	3	18	Darmi Almond	T	Extra	Extra	10	22000.00	f
7	3	1	Darmi Plain	T	Extra	Extra	1	0.00	t
8	4	3	Darmi Anggur	T	Extra	Extra	2	15000.00	f
9	4	1	Darmi Plain	T	Extra	Extra	1	0.00	t
10	5	3	Darmi Anggur	M	Extra	Less	2	18000.00	f
11	5	12	Darmi Cadbury	M	Normal	Normal	1	25000.00	f
12	5	1	Darmi Plain	T	Normal	Normal	1	0.00	t
13	6	10	Darmi Cheese	M	Normal	Extra	5	20000.00	f
14	6	4	Darmi Cokelat	M	Extra	Normal	3	20000.00	f
15	6	1	Darmi Plain	T	Extra	Normal	1	0.00	t
16	7	19	Darmi OT	M	Normal	Normal	1	45000.00	f
17	7	19	Darmi OT	T	Extra	Extra	2	35000.00	f
18	7	19	Darmi OT	M	Extra	Extra	1	45000.00	f
19	7	1	Darmi Plain	T	Extra	Extra	1	0.00	t
20	8	20	Darmi susu jahe	T	Normal	Normal	1	15000.00	f
21	8	20	Darmi susu jahe	M	Extra	Extra	1	25000.00	f
22	8	1	Darmi Plain	T	Extra	Extra	1	0.00	t
\.


--
-- TOC entry 5070 (class 0 OID 16602)
-- Dependencies: 221
-- Data for Name: suk_menu; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_menu (id, nama, harga_tiny, harga_monster, stok) FROM stdin;
2	Darmi Moka	15000	18000	50
5	Darmi Vanilla	17000	20000	57
6	Darmi Taro	19000	22000	50
7	Darmi Greentea	19000	22000	50
8	Darmi ChocoOat	16000	19000	50
9	Darmi Regal	17000	20000	50
11	Darmi Cookies	17000	20000	50
14	Darmi Pisang	17000	20000	50
15	Darmi Strawberry	19000	22000	50
16	Darmi Lychee	21000	24000	50
17	Darmi Mangga	21000	24000	50
13	Darmi Melon	17000	20000	60
12	Darmi Cadbury	22000	25000	46
3	Darmi Anggur	15000	18000	50
10	Darmi Cheese	17000	20000	45
4	Darmi Cokelat	17000	20000	47
19	Darmi OT	35000	45000	56
18	Darmi Almond	22000	25000	70
20	Darmi susu jahe	15000	25000	28
1	Darmi Plain	14000	17000	44
\.


--
-- TOC entry 5076 (class 0 OID 16678)
-- Dependencies: 227
-- Data for Name: suk_payment_method; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_payment_method (id, penjualan_id, nama_metode, penyedia) FROM stdin;
1	1	QRIS	Digital Wallet / M-Banking
2	2	Tunai	Cash
3	3	Tunai	Cash
4	4	Tunai	Cash
5	5	QRIS	Digital Wallet / M-Banking
6	6	Debit	Mesin EDC
7	7	QRIS	Digital Wallet / M-Banking
8	8	QRIS	Digital Wallet / M-Banking
\.


--
-- TOC entry 5072 (class 0 OID 16620)
-- Dependencies: 223
-- Data for Name: suk_penjualan; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_penjualan (id, nomor_nota, waktu, nama_toko, lokasi_toko, alamat_toko, kasir, jenis_order, subtotal, pajak, pembulatan, total) FROM stdin;
1	SI-20261123-0001	2026-11-23 00:47:57.677859	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	125000.00	12500.00	0.00	137500.00
2	SI-20261123-0002	2026-11-23 00:48:51.459982	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Dine In (DI)	17000.00	1700.00	0.00	18700.00
3	SI-20261124-0003	2026-11-24 02:01:56.54263	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	295000.00	29500.00	0.00	324500.00
4	SI-20261124-0004	2026-11-24 02:03:08.408571	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	30000.00	3000.00	0.00	33000.00
5	SI-20261124-0005	2026-11-24 02:10:18.170558	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	61000.00	6100.00	0.00	67100.00
6	SI-20261124-0006	2026-11-24 10:02:03.483089	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	160000.00	16000.00	0.00	176000.00
7	SI-20261201-0007	2026-12-01 22:49:37.500543	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	160000.00	16000.00	0.00	176000.00
8	SI-20261203-0008	2026-12-03 12:17:35.247525	SUK IYOTAK	SUK IYOTAK | T-Space Universitas Tarumanagara	Jl. Letjen S. Parman, Grogol Petamburan, Jakarta Barat	iyotak	Take Away (TA)	40000.00	4000.00	0.00	44000.00
\.


--
-- TOC entry 5080 (class 0 OID 16714)
-- Dependencies: 231
-- Data for Name: suk_penjualan_voucher; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_penjualan_voucher (id, penjualan_id, voucher_id) FROM stdin;
1	1	1
2	2	1
3	3	1
4	4	1
5	5	1
6	6	1
7	7	1
8	8	1
\.


--
-- TOC entry 5078 (class 0 OID 16696)
-- Dependencies: 229
-- Data for Name: suk_voucher; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.suk_voucher (id, kode, nama, menu_gratis_id) FROM stdin;
1	FREE-PLAIN	Promo Gratis Darmi Plain	1
\.


--
-- TOC entry 5092 (class 0 OID 0)
-- Dependencies: 224
-- Name: suk_detail_penjualan_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_detail_penjualan_id_seq', 22, true);


--
-- TOC entry 5093 (class 0 OID 0)
-- Dependencies: 220
-- Name: suk_menu_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_menu_id_seq', 20, true);


--
-- TOC entry 5094 (class 0 OID 0)
-- Dependencies: 226
-- Name: suk_payment_method_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_payment_method_id_seq', 8, true);


--
-- TOC entry 5095 (class 0 OID 0)
-- Dependencies: 222
-- Name: suk_penjualan_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_penjualan_id_seq', 8, true);


--
-- TOC entry 5096 (class 0 OID 0)
-- Dependencies: 230
-- Name: suk_penjualan_voucher_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_penjualan_voucher_id_seq', 8, true);


--
-- TOC entry 5097 (class 0 OID 0)
-- Dependencies: 228
-- Name: suk_voucher_id_seq; Type: SEQUENCE SET; Schema: public; Owner: postgres
--

SELECT pg_catalog.setval('public.suk_voucher_id_seq', 1, true);


--
-- TOC entry 4903 (class 2606 OID 16666)
-- Name: suk_detail_penjualan suk_detail_penjualan_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_detail_penjualan
    ADD CONSTRAINT suk_detail_penjualan_pkey PRIMARY KEY (id);


--
-- TOC entry 4895 (class 2606 OID 16618)
-- Name: suk_menu suk_menu_nama_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_menu
    ADD CONSTRAINT suk_menu_nama_key UNIQUE (nama);


--
-- TOC entry 4897 (class 2606 OID 16616)
-- Name: suk_menu suk_menu_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_menu
    ADD CONSTRAINT suk_menu_pkey PRIMARY KEY (id);


--
-- TOC entry 4905 (class 2606 OID 16689)
-- Name: suk_payment_method suk_payment_method_penjualan_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_payment_method
    ADD CONSTRAINT suk_payment_method_penjualan_id_key UNIQUE (penjualan_id);


--
-- TOC entry 4907 (class 2606 OID 16687)
-- Name: suk_payment_method suk_payment_method_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_payment_method
    ADD CONSTRAINT suk_payment_method_pkey PRIMARY KEY (id);


--
-- TOC entry 4899 (class 2606 OID 16645)
-- Name: suk_penjualan suk_penjualan_nomor_nota_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan
    ADD CONSTRAINT suk_penjualan_nomor_nota_key UNIQUE (nomor_nota);


--
-- TOC entry 4901 (class 2606 OID 16643)
-- Name: suk_penjualan suk_penjualan_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan
    ADD CONSTRAINT suk_penjualan_pkey PRIMARY KEY (id);


--
-- TOC entry 4913 (class 2606 OID 16724)
-- Name: suk_penjualan_voucher suk_penjualan_voucher_penjualan_id_voucher_id_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan_voucher
    ADD CONSTRAINT suk_penjualan_voucher_penjualan_id_voucher_id_key UNIQUE (penjualan_id, voucher_id);


--
-- TOC entry 4915 (class 2606 OID 16722)
-- Name: suk_penjualan_voucher suk_penjualan_voucher_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan_voucher
    ADD CONSTRAINT suk_penjualan_voucher_pkey PRIMARY KEY (id);


--
-- TOC entry 4909 (class 2606 OID 16707)
-- Name: suk_voucher suk_voucher_kode_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_voucher
    ADD CONSTRAINT suk_voucher_kode_key UNIQUE (kode);


--
-- TOC entry 4911 (class 2606 OID 16705)
-- Name: suk_voucher suk_voucher_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_voucher
    ADD CONSTRAINT suk_voucher_pkey PRIMARY KEY (id);


--
-- TOC entry 4916 (class 2606 OID 16672)
-- Name: suk_detail_penjualan suk_detail_penjualan_menu_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_detail_penjualan
    ADD CONSTRAINT suk_detail_penjualan_menu_id_fkey FOREIGN KEY (menu_id) REFERENCES public.suk_menu(id) ON UPDATE CASCADE;


--
-- TOC entry 4917 (class 2606 OID 16667)
-- Name: suk_detail_penjualan suk_detail_penjualan_penjualan_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_detail_penjualan
    ADD CONSTRAINT suk_detail_penjualan_penjualan_id_fkey FOREIGN KEY (penjualan_id) REFERENCES public.suk_penjualan(id) ON DELETE CASCADE;


--
-- TOC entry 4918 (class 2606 OID 16690)
-- Name: suk_payment_method suk_payment_method_penjualan_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_payment_method
    ADD CONSTRAINT suk_payment_method_penjualan_id_fkey FOREIGN KEY (penjualan_id) REFERENCES public.suk_penjualan(id) ON DELETE CASCADE;


--
-- TOC entry 4920 (class 2606 OID 16725)
-- Name: suk_penjualan_voucher suk_penjualan_voucher_penjualan_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan_voucher
    ADD CONSTRAINT suk_penjualan_voucher_penjualan_id_fkey FOREIGN KEY (penjualan_id) REFERENCES public.suk_penjualan(id) ON DELETE CASCADE;


--
-- TOC entry 4921 (class 2606 OID 16730)
-- Name: suk_penjualan_voucher suk_penjualan_voucher_voucher_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_penjualan_voucher
    ADD CONSTRAINT suk_penjualan_voucher_voucher_id_fkey FOREIGN KEY (voucher_id) REFERENCES public.suk_voucher(id);


--
-- TOC entry 4919 (class 2606 OID 16708)
-- Name: suk_voucher suk_voucher_menu_gratis_id_fkey; Type: FK CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.suk_voucher
    ADD CONSTRAINT suk_voucher_menu_gratis_id_fkey FOREIGN KEY (menu_gratis_id) REFERENCES public.suk_menu(id) ON UPDATE CASCADE;


-- Completed on 2026-12-03 20:24:59

--
-- PostgreSQL database dump complete
--

\unrestrict i0tdrIj7keovwmdUiZSe8oWsRk7O5Ks8hyJgPaiqcGqkeuse8jtVuKFkOI8xxoA

