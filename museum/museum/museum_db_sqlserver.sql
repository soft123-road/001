/*
  museum_db —— SQL Server (T-SQL) 版本
  由 Navicat MySQL 导出脚本转换而来，可直接在 SSMS 中执行。

  主要改动：
  1. 移除 SET NAMES / FOREIGN_KEY_CHECKS（MySQL 专有）
  2. 反引号 ` ` 改为方括号 [ ]
  3. AUTO_INCREMENT -> IDENTITY(1,1)；bigint(20)/int(11) -> bigint/int；tinyint(1) -> bit
  4. varchar/text -> nvarchar/nvarchar(max)；timestamp -> datetime2；json -> nvarchar(max)
  5. CURRENT_TIMESTAMP -> SYSDATETIME()；去掉 CHARACTER SET / COLLATE / ENGINE / ROW_FORMAT
  6. 列 COMMENT 转为行尾 -- 注释；表 COMMENT 转为 CREATE TABLE 前注释
  7. INDEX 改为独立 CREATE INDEX；外键 ON UPDATE RESTRICT 去掉（等价 NO ACTION）
  8. 建表顺序按外键依赖调整：先建被引用表，再建有外键的表
  9. INSERT 前加 SET IDENTITY_INSERT 以保留原显式 id
  10. 视图去掉 ALGORITHM / SQL SECURITY；GROUP BY 补齐所有非聚合列
  11. MySQL 的 ON UPDATE CURRENT_TIMESTAMP 自动更新在 SQL Server 需触发器实现，
      本脚本未加触发器；如需自动更新可补充。
*/
SET NOCOUNT ON;
GO

-- ========== 先删除子表/视图，避免外键阻碍重建 ==========
IF OBJECT_ID(N'dbo.view_exhibition_details', N'V') IS NOT NULL DROP VIEW [dbo].[view_exhibition_details];
IF OBJECT_ID(N'dbo.view_collection_details', N'V') IS NOT NULL DROP VIEW [dbo].[view_collection_details];
IF OBJECT_ID(N'dbo.user_exhibition_favorites', N'U') IS NOT NULL DROP TABLE [dbo].[user_exhibition_favorites];
IF OBJECT_ID(N'dbo.user_collection_favorites', N'U') IS NOT NULL DROP TABLE [dbo].[user_collection_favorites];
IF OBJECT_ID(N'dbo.exhibition_reservations', N'U') IS NOT NULL DROP TABLE [dbo].[exhibition_reservations];
IF OBJECT_ID(N'dbo.news', N'U') IS NOT NULL DROP TABLE [dbo].[news];
IF OBJECT_ID(N'dbo.exhibitions', N'U') IS NOT NULL DROP TABLE [dbo].[exhibitions];
IF OBJECT_ID(N'dbo.collections', N'U') IS NOT NULL DROP TABLE [dbo].[collections];
IF OBJECT_ID(N'dbo.users', N'U') IS NOT NULL DROP TABLE [dbo].[users];
GO


-- ========== 用户表 users ==========
CREATE TABLE [dbo].[users] (
    [id]         bigint IDENTITY(1,1) NOT NULL,
    [username]   nvarchar(50)  NOT NULL,          -- 用户名
    [password]   nvarchar(255) NOT NULL,          -- 密码
    [name]       nvarchar(100) NOT NULL,          -- 姓名
    [email]      nvarchar(100) NOT NULL,          -- 邮箱
    [avatar]     nvarchar(max) NULL,              -- 头像URL
    [created_at] datetime2 NULL DEFAULT (SYSDATETIME()),  -- 创建时间
    [updated_at] datetime2 NULL DEFAULT (SYSDATETIME()),  -- 更新时间
    [status]     nvarchar(255) NULL DEFAULT (N'active'),  -- 用户状态
    CONSTRAINT [PK_users] PRIMARY KEY CLUSTERED ([id]),
    CONSTRAINT [UQ_users_username] UNIQUE NONCLUSTERED ([username])
);
GO
CREATE INDEX [idx_username] ON [dbo].[users]([username]);
CREATE INDEX [idx_email]    ON [dbo].[users]([email]);
GO

-- ---------- 数据：users ----------

SET IDENTITY_INSERT [dbo].[users] ON;

INSERT INTO [dbo].[users] ([id], [username], [password], [name], [email], [avatar], [created_at], [updated_at], [status]) VALUES (1, N'admin', N'123456', N'管理员', N'admin@museum.cn', N'https://www.keaitupian.cn/cjpic/frombd/1/253/728328963/1751682274.jpg', N'2025-08-04 20:16:29', N'2025-09-18 20:46:25', N'active');

INSERT INTO [dbo].[users] ([id], [username], [password], [name], [email], [avatar], [created_at], [updated_at], [status]) VALUES (2, N'visitor', N'123456', N'游客', N'visitor@museum.cn', N'https://th.bing.com/th/id/R.b9f7de179b62ca7d38f1706aeaaae4c2?rik=dzdrx%2fbtaSXbng&riu=http%3a%2f%2fpic.imeitou.com%2fuploads%2fallimg%2f221008%2f8-22100Q64505-50.jpg&ehk=2oygd%2fXK1fFW5GNVsJhdlTU8EWwN2pQlJv962IEzjsI%3d&risl=&pid=ImgRaw&r=0', N'2025-08-04 20:16:29', N'2025-09-18 20:46:29', N'active');

INSERT INTO [dbo].[users] ([id], [username], [password], [name], [email], [avatar], [created_at], [updated_at], [status]) VALUES (3, N'zhx', N'123456', N'一只小松鼠', N'2408958888@qq.com', N'https://img.touxiangkong.com/uploads/allimg/2023021313/lusceitqja2.jpg', N'2025-08-04 21:07:09', N'2025-09-18 20:46:37', N'active');

SET IDENTITY_INSERT [dbo].[users] OFF;
GO


-- ========== 文物表 collections ==========
CREATE TABLE [dbo].[collections] (
    [id]          bigint IDENTITY(1,1) NOT NULL,
    [category]    nvarchar(100) NOT NULL,          -- 分类
    [name]        nvarchar(200) NOT NULL,          -- 文物名称
    [dynasty]     nvarchar(100) NOT NULL,          -- 朝代
    [year]        nvarchar(100) NOT NULL,          -- 年代
    [image]       nvarchar(max) NOT NULL,          -- 图片URL
    [description] nvarchar(max) NOT NULL,          -- 描述
    [material]    nvarchar(100) NOT NULL,          -- 材质
    [size]        nvarchar(200) NOT NULL,          -- 尺寸
    [location]    nvarchar(100) NOT NULL,          -- 展厅位置
    [created_at]  datetime2 NULL DEFAULT (SYSDATETIME()),  -- 创建时间
    [updated_at]  datetime2 NULL DEFAULT (SYSDATETIME()),  -- 更新时间
    CONSTRAINT [PK_collections] PRIMARY KEY CLUSTERED ([id])
);
GO
CREATE INDEX [idx_category] ON [dbo].[collections]([category]);
CREATE INDEX [idx_dynasty]  ON [dbo].[collections]([dynasty]);
CREATE INDEX [idx_name]     ON [dbo].[collections]([name]);
GO

-- ---------- 数据：collections ----------

SET IDENTITY_INSERT [dbo].[collections] ON;

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (1, N'考古发掘品', N'司母戊鼎', N'商代晚期', N'公元前13世纪', N'https://ts1.tc.mm.bing.net/th/id/R-C.a79b3ac48abfe6e4fa1d1884ce237fa5?rik=ep7i5qSvN6Me%2bg&riu=http%3a%2f%2fhndingdu.com%2fuploads%2feditor%2f20200810%2f1597030163761916.jpg&ehk=jnXNsljirTQ2TLH%2biVfaV5dnhjlXbcBdZ4aWozQIbKk%3d&risl=&pid=ImgRaw&r=0', N'司母戊鼎，中国商代晚期青铜器，为后母戊鼎或后母癸鼎。司母戊鼎是商代铸造的一座铜鼎，高133厘米，重达832.84千克，是中国现存最大的青铜器。出土于中国河南安阳，现收藏于中国国家博物馆。', N'青铜', N'高133厘米，宽110厘米，重832.84千克', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (2, N'青铜文物', N'毛公鼎', N'西周晚期', N'公元前9世纪', N'https://ts1.tc.mm.bing.net/th/id/R-C.4024726af055f89f2fc554649d2f9057?rik=ml8JkuXOgJDTCQ&riu=http%3a%2f%2fn.sinaimg.cn%2fsinacn20%2f91%2fw449h442%2f20180328%2fead5-fysqfni0737882.jpg&ehk=77bq%2bK4j%2bJazT8PEvT2fbHHTfRo0RhMT0kXi%2fT7qxlg%3d&risl=&pid=ImgRaw&r=0', N'毛公鼎，西周晚期青铜器，为周宣王时器物。通高53.8厘米，口径47.9厘米，重34.6千克。鼎内铸有铭文497字，是中国目前所知最长的西周青铜器铭文，对研究西周历史有重要价值。', N'青铜', N'高53.8厘米，口径47.9厘米，重34.6千克', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (3, N'国宝文物', N'中山王鼎', N'战国', N'公元前4世纪', N'https://tse1-mm.cn.bing.net/th/id/OIP-C.Nuj-yrCTcSb3G3xSuZaMrAHaFj?rs=1&pid=ImgDetMain', N'中山王鼎，战国时期中山国青铜器，1977年河北平山县三汲村战国墓出土。为战国时期中山国国王器物，鼎高59厘米，口径62厘米，重达86千克。', N'青铜', N'高59厘米，口径62厘米，重86千克', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (4, N'传世品', N'云纹铜禁', N'商代', N'公元前16-11世纪', N'https://tse2-mm.cn.bing.net/th/id/OIP-C.EGrzZ3K6lG9kSdNICqpXfAHaFs?rs=1&pid=ImgDetMain', N'云纹铜禁是商代青铜器，造型独特，纹饰精美。器身饰有云纹图案，具有很高的艺术价值和历史价值。', N'青铜', N'高42厘米，重25千克', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (5, N'货币', N'开元通宝888', N'唐代', N'公元621年', N'https://tse1-mm.cn.bing.net/th/id/OIP-C.66eAkMHhNU1ET-nEFq7ffQHaHa?rs=1&pid=ImgDetMain', N'开元通宝是唐高祖武德四年（621年）开始铸造的钱币，是中国历史上使用时间最长的钱币之一，对后世钱币的铸造产生了深远影响。', N'青铜', N'直径2.4厘米', N'二层展厅', N'2025-08-04 20:16:29', N'2025-09-18 12:25:47');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (6, N'民族民俗文物', N'十二生肖铜像', N'清代', N'公元1860年', N'https://tse2.mm.bing.net/th/id/OIP.k1bI2AaQ9Nsw7BK7z9nNHwHaGo?rs=1&pid=ImgDetMain&o=7&rm=3', N'清代十二生肖铜像，原为圆明园海晏堂喷泉装饰，1860年被掠夺至海外，目前部分已回归祖国。十二生肖铜像体现了中国传统文化与西方艺术的融合。', N'青铜', N'高约45厘米', N'二层展厅', N'2025-08-04 20:16:29', N'2025-08-04 22:31:52');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (7, N'古籍善本', N'四库全书', N'清代', N'公元1782年', N'https://tse2-mm.cn.bing.net/th/id/OIP-C.6lIS9if1H_n8oEsroYYauAHaET?rs=1&pid=ImgDetMain', N'四库全书是清乾隆年间编纂的大型丛书，共收录3500余种古籍，7.9万卷，是中国古代最大的丛书，也是中华文化宝库中的瑰宝。', N'纸质', N'高27厘米，宽17厘米', N'三层展厅', N'2025-08-04 20:16:29', N'2025-08-04 22:31:10');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (8, N'外国文物', N'希腊陶罐', N'古希腊', N'公元前5世纪', N'https://tse2-mm.cn.bing.net/th/id/OIP-C.y9LahzByT8iwQPprDvoDDwHaHp?rs=1&pid=ImgDetMain', N'古希腊黑绘陶罐，是古希腊陶艺的代表作品，罐身绘有希腊神话场景，具有重要的艺术价值和历史价值。', N'陶器', N'高35厘米', N'四层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (9, N'艺术品', N'千里江山图', N'北宋', N'公元11世纪', N'https://tse4-mm.cn.bing.net/th/id/OIP-C.pWtbhwgBA8_Z_qDAYOihwgHaFj?rs=1&pid=ImgDetMain', N'《千里江山图》是北宋画家王希孟创作的青绿山水画，全长11.9米，是中国十大传世名画之一，被誉为中国山水画的巅峰之作。', N'绢本设色', N'长11.9米，高51.5厘米', N'三层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (10, N'考古发掘品', N'马踏飞燕', N'东汉', N'公元2世纪', N'https://tse3-mm.cn.bing.net/th/id/OIP-C.Ke4KdYMlIsMewLxCxRji-QHaFq?rs=1&pid=ImgDetMain', N'马踏飞燕，又称"马超龙雀"，是1969年在甘肃武威雷台汉墓出土的东汉青铜器，被誉为"中国旅游标志"，展现了汉代工匠的高超技艺。', N'青铜', N'高34.5厘米，长45厘米', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (11, N'青铜文物', N'曾侯乙编钟', N'战国', N'公元前5世纪', N'https://tse3-mm.cn.bing.net/th/id/OIP-C.Du-GcSpYRzV9dMC9nwRJzAHaE8?rs=1&pid=ImgDetMain', N'曾侯乙编钟是1978年在湖北随县曾侯乙墓出土的战国时期乐器，共65件，是中国出土的规模最大、保存最完整的古代编钟，被誉为"中华第一国宝"。', N'青铜', N'最大钟高153.4厘米，重203.6千克', N'特展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[collections] ([id], [category], [name], [dynasty], [year], [image], [description], [material], [size], [location], [created_at], [updated_at]) VALUES (12, N'传世品', N'大克鼎', N'西周', N'公元前11-10世纪', N'https://ts1.tc.mm.bing.net/th/id/R-C.c18b162c833c3b636de70db582456dc8?rik=UQ4b5akS5EVRLg&riu=http%3a%2f%2f5b0988e595225.cdn.sohucs.com%2fimages%2f20200126%2f0c4301628f4745cba5b363aad3fc01e6.jpeg&ehk=N%2b%2b0zxS5CuXm2z2YQvOUXc6iepxAjtLZokASjQ%2bxY6I%3d&risl=&pid=ImgRaw&r=0', N'大克鼎是西周早期青铜器，铭文记载了周成王赏赐大克的事迹，对研究西周历史具有重要价值。', N'青铜', N'高44.5厘米，口径38厘米，重29.15千克', N'一层展厅', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

SET IDENTITY_INSERT [dbo].[collections] OFF;
GO


-- ========== 展览表 exhibitions ==========
CREATE TABLE [dbo].[exhibitions] (
    [id]          bigint IDENTITY(1,1) NOT NULL,
    [title]       nvarchar(200) NOT NULL,          -- 展览标题
    [subtitle]    nvarchar(300) NULL,              -- 副标题
    [period]      nvarchar(100) NOT NULL,          -- 展览时期
    [location]    nvarchar(100) NOT NULL,          -- 展厅位置
    [image]       nvarchar(max) NOT NULL,          -- 展览图片URL
    [description] nvarchar(max) NOT NULL,          -- 展览描述
    [highlights]  nvarchar(max) NULL,              -- 精选展品(JSON数组)
    [start_date]  date NOT NULL,                   -- 开始日期
    [end_date]    nvarchar(50) NOT NULL,           -- 结束日期
    [is_active]   bit NULL DEFAULT (1),            -- 是否活跃
    [created_at]  datetime2 NULL DEFAULT (SYSDATETIME()),  -- 创建时间
    [updated_at]  datetime2 NULL DEFAULT (SYSDATETIME()),  -- 更新时间
    CONSTRAINT [PK_exhibitions] PRIMARY KEY CLUSTERED ([id])
);
GO
CREATE INDEX [idx_title]     ON [dbo].[exhibitions]([title]);
CREATE INDEX [idx_period]    ON [dbo].[exhibitions]([period]);
CREATE INDEX [idx_is_active] ON [dbo].[exhibitions]([is_active]);
GO

-- ---------- 数据：exhibitions ----------

SET IDENTITY_INSERT [dbo].[exhibitions] ON;

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (1, N'古代中国666', N'文明起源与早期发展', N'常设展览', N'南1号展厅', N'https://tse4-mm.cn.bing.net/th/id/OIP-C.ij9JEEfCpquzzoAk5Jq-CAHaFj?rs=1&pid=ImgDetMain', N'展览以时间为序，展示了从旧石器时代晚期到秦统一前中国大地上的文明发展历程。通过陶器、玉器、青铜器等文物，展现了中华文明的起源与早期发展。', N'["仰韶文化彩陶", "良渚文化玉器", "商代青铜器", "西周礼乐文明"]', N'2011-03-01', N'长期', 1, N'2025-08-04 20:16:29', N'2025-08-04 21:58:39');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (2, N'辉煌中华', N'统一多民族国家的发展历程', N'常设展览', N'北1号展厅', N'https://pic3.zhimg.com/v2-b99f532b4060dadf6a1c99d4c3039cd4_r.jpg?source=1940ef5c', N'展览以中国统一多民族国家的发展历程为主线，展示了秦汉至明清时期中国的政治、经济、文化发展以及各民族交往融合的历史。', N'["秦始皇兵马俑", "汉代丝绸之路文物", "唐三彩", "宋元明清瓷器"]', N'2011-03-01', N'长期', 1, N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (3, N'复兴之路', N'中国近现代史展览', N'常设展览', N'南7号展厅', N'https://n.sinaimg.cn/sinacn20123/300/w1620h1080/20190904/037f-ieaiqik2941853.jpg', N'展览以中国近代以来的历史进程为主线，展示了从1840年鸦片战争到中国特色社会主义新时代的历史进程，反映了中国人民为实现民族复兴而奋斗的历史。', N'["第一次鸦片战争文物", "辛亥革命文物", "抗日战争文物", "建国文物"]', N'2011-03-01', N'长期', 1, N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (4, N'中国古代书法艺术', N'从甲骨文到明清书法', N'临时展览', N'南3号展厅', N'https://ts1.tc.mm.bing.net/th/id/R-C.e84881d7731b3332493a3009787258c6?rik=WpyaLS3SkRd%2bqw&riu=http%3a%2f%2fnwzimg.wezhan.cn%2fcontents%2fsitefiles2037%2f10188803%2fimages%2f15243444.jpg&ehk=%2fc5ZxrmYMj4M0ZPcLwTxooSJI9VPNgiKdsO0QoK48HQ%3d&risl=&pid=ImgRaw&r=0', N'展览展示了中国书法艺术从甲骨文、金文到明清书法的发展历程，包括众多历代书法名家的代表作品。', N'["甲骨文", "汉隶", "唐楷", "宋元明清书法"]', N'2025-08-04', N'2025-08-18', 0, N'2025-08-04 20:16:29', N'2025-08-05 01:23:55');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (5, N'丝绸之路文明', N'东西方文化交流的见证', N'临时展览', N'北3号展厅', N'https://tse2-mm.cn.bing.net/th/id/OIP-C.jz-BDyIlHPcs7gvtAgkROgHaFO?rs=1&pid=ImgDetMain', N'展览通过丝绸、陶瓷、金银器等文物，展示了古代丝绸之路沿线的文化交流与贸易往来，反映了东西方文明的交融互鉴。', N'["汉唐丝绸", "波斯银器", "唐三彩骆驼", "丝路货币"]', N'2025-09-01', N'2025-12-01', 1, N'2025-08-04 20:16:29', N'2025-08-05 01:24:47');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (6, N'中华文明瑰宝', N'国博馆藏精品展', N'临时展览', N'中央展厅', N'https://pic3.zhimg.com/v2-fc0396c5978ec60fa1058f6c804901ca_b.jpg', N'展览精选国家博物馆馆藏文物精品，包括青铜器、玉器、瓷器、书画等，全面展示中华文明的辉煌成就和文化魅力。', N'["司母戊鼎", "大盂鼎", "四羊方尊", "千里江山图"]', N'2025-10-01', N'2025-01-01', 1, N'2025-08-04 20:16:29', N'2025-08-05 01:24:47');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (7, N'燕赵文化展', N'华北地区古代文明', N'临时展览', N'北4号展厅', N'https://ts1.tc.mm.bing.net/th/id/R-C.a8aa20d2b2ab1358518757e34e6def38?rik=hIV7xq5jOTuOHA&riu=http%3a%2f%2fwenhui.whb.cn%2fu%2fcms%2fwww%2f202106%2f1718320709i0.jpg&ehk=lwphjIvu3vvWk2wkLK1ZfEu2rP4Z5xAVmNcbGmKeDyM%3d&risl=&pid=ImgRaw&r=0', N'展览展示了燕赵地区(今河北、北京、天津一带)从先秦到明清的历史文化发展，通过文物展现了该地区在中华文明发展中的重要地位。', N'["燕国文物", "赵国文物", "中山国文物", "辽金文物"]', N'2025-07-01', N'2025-10-01', 0, N'2025-08-04 20:16:29', N'2025-08-05 01:24:47');

INSERT INTO [dbo].[exhibitions] ([id], [title], [subtitle], [period], [location], [image], [description], [highlights], [start_date], [end_date], [is_active], [created_at], [updated_at]) VALUES (8, N'中国古代绘画艺术', N'从汉代到清代', N'临时展览', N'南5号展厅', N'https://ts1.tc.mm.bing.net/th/id/R-C.be0dd4ad7f93087bdd0d5ab89c0a1f96?rik=j9sx1Fd5rKQSoQ&riu=http%3a%2f%2fwww.goldcorn.cn%2fdata%2fallimg%2f230607%2f1_230607050116_1.jpg&ehk=XX30E9vD5rgG5tn%2fFJbUWH3OOebR2mAxN2B1fCBqN%2b4%3d&risl=&pid=ImgRaw&r=0', N'展览通过精选的历代绘画作品，展示了中国绘画艺术从汉代到清代的发展历程，包括人物画、山水画、花鸟画等不同类型的代表作品。', N'["字画"]', N'2025-01-15', N'2025-04-15', 1, N'2025-08-04 20:16:29', N'2025-09-18 19:24:07');

SET IDENTITY_INSERT [dbo].[exhibitions] OFF;
GO


-- ========== 新闻表 news ==========
CREATE TABLE [dbo].[news] (
    [id]         bigint IDENTITY(1,1) NOT NULL,
    [title]      nvarchar(300) NOT NULL,          -- 新闻标题
    [date]       date NOT NULL,                   -- 发布日期
    [image]      nvarchar(max) NOT NULL,          -- 新闻图片URL
    [summary]    nvarchar(max) NOT NULL,          -- 新闻摘要
    [content]    nvarchar(max) NOT NULL,          -- 新闻内容
    [category]   nvarchar(100) NOT NULL,          -- 新闻分类
    [created_at] datetime2 NULL DEFAULT (SYSDATETIME()),  -- 创建时间
    [updated_at] datetime2 NULL DEFAULT (SYSDATETIME()),  -- 更新时间
    CONSTRAINT [PK_news] PRIMARY KEY CLUSTERED ([id])
);
GO
CREATE INDEX [idx_title]    ON [dbo].[news]([title]);
CREATE INDEX [idx_date]     ON [dbo].[news]([date]);
CREATE INDEX [idx_category] ON [dbo].[news]([category]);
GO

-- ---------- 数据：news ----------

SET IDENTITY_INSERT [dbo].[news] ON;

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (1, N'中国国家博物馆联合浙江省博物馆推出"吴越国文物特展"', N'2023-11-15', N'https://tse2-mm.cn.bing.net/th/id/OIP-C.p6H27cnI3YW1YI3QV7-nBgHaEf?rs=1&pid=ImgDetMain', N'本次展览精选吴越国文物100余件，全面展示了五代十国时期吴越国的历史文化与艺术成就。', N'<p>中国国家博物馆联合浙江省博物馆于2023年11月15日推出"吴越风华——吴越国文物特展"。本次展览精选吴越国文物100余件，全面展示了五代十国时期吴越国的历史文化与艺术成就。</p><p>吴越国(907-978年)是五代十国时期位于今浙江、上海、江苏南部和福建北部地区的割据政权，由钱镠建立。吴越国虽然存在时间不长，但在经济、文化、艺术等方面都取得了显著成就，特别是在丝织、陶瓷、书画等领域留下了许多珍贵文物。</p><p>本次展览分为"王国兴衰"、"经济繁荣"、"文化艺术"三个单元，通过文物展示吴越国的政治演变、经济发展和文化艺术成就。展览将持续至2024年2月15日，欢迎广大观众前来参观。</p>', N'展览动态', N'2025-08-04 20:16:29', N'2025-09-18 19:48:41');

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (2, N'国博举办"博物馆与青少年教育"学术研讨会', N'2023-10-20', N'https://www.mct.gov.cn/preview/whzx/zsdw/zggjbwg/202408/W020240829355484728749.jpg', N'研讨会邀请国内外博物馆教育专家，探讨博物馆在青少年教育中的作用与创新方法。', N'<p>2023年10月20日，中国国家博物馆举办了"博物馆与青少年教育"学术研讨会。来自国内外20多家博物馆和教育机构的专家学者参加了会议，共同探讨博物馆在青少年教育中的作用与创新方法。</p><p>会议围绕"博物馆教育的理念与实践"、"数字技术与博物馆教育创新"、"博物馆与学校教育的融合"等主题展开讨论。与会专家分享了各自机构在博物馆教育领域的实践经验和创新成果，并就如何提升博物馆教育质量、增强博物馆教育吸引力等问题进行了深入交流。</p><p>国家博物馆教育部主任表示，博物馆作为重要的社会文化教育机构，在青少年教育中具有不可替代的作用。未来，国家博物馆将进一步创新教育方式，丰富教育内容，为青少年提供更多优质的博物馆教育资源和体验。</p>', N'学术活动', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (3, N'国博修复完成明代青花瓷器"江山如画"尊', N'2023-09-05', N'https://p5.itc.cn/images01/20210203/a9a52941eb704975a5f98c5051797de9.png', N'经过半年的精心修复，明代永乐年间的青花瓷器"江山如画"尊已完成修复，即将展出。', N'<p>中国国家博物馆文物保护部近日宣布，经过半年的精心修复，明代永乐年间的青花瓷器"江山如画"尊已完成修复工作，即将在国博展出。</p><p>这件"江山如画"尊高58厘米，口径28厘米，为明代永乐年间景德镇御窑厂烧制的青花瓷器精品。瓷尊通体以青花绘制山水风景，笔法细腻，层次丰富，展现了明代早期青花瓷的艺术特色和烧制工艺。该瓷尊在20世纪80年代出土时已有多处破损，此次修复工作历时半年，采用了多种先进的文物修复技术。</p><p>国博文物保护部主任介绍，此次修复工作秉持"最小干预"原则，在保留文物原有特征的基础上，对破损部位进行了修复和加固。修复后的"江山如画"尊将于下月在国博"明代御窑瓷器特展"中展出。</p>', N'文物保护', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (4, N'国博推出数字展览"丝路瑰宝"', N'2023-08-15', N'https://tse3-mm.cn.bing.net/th/id/OIP-C.MExoILaqyoHuMoA1394L_wHaD0?rs=1&pid=ImgDetMain', N'国博利用数字技术推出线上展览"丝路瑰宝"，让观众足不出户即可领略丝绸之路文化遗产。', N'<p>中国国家博物馆于2023年8月15日推出数字展览"丝路瑰宝"，利用3D建模、VR等数字技术，全面展示丝绸之路沿线的文化遗产与文物精品。</p><p>此次数字展览精选了国博馆藏的200余件与丝绸之路相关的文物，包括丝织品、陶瓷器、金银器、玻璃器等，通过高清3D模型、全景展示等方式，让观众足不出户即可近距离欣赏这些珍贵文物。展览还融入了丝路音乐、视频解说等多媒体元素，为观众提供沉浸式的观展体验。</p><p>国博数字展览负责人表示，数字技术为博物馆展览提供了新的可能性，未来国博将继续探索数字化展览的创新方式，推出更多优质的数字文化产品。观众可通过国博官网或"国博云展厅"小程序参观此次数字展览。</p>', N'数字展览', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (5, N'国博举办"文物医院开放日"活动', N'2023-07-18', N'https://ts1.tc.mm.bing.net/th/id/R-C.7440fc55562faf82992d9b7067724d93?rik=m%2bXVYBx0fM7fDw&riu=http%3a%2f%2fwenhui.whb.cn%2fu%2fcms%2fwww%2f202306%2f21211646naaz.jpg&ehk=rDWK7kF4sMGlRdfJHlwoa2LU2RIHsgvd0rqS3CTWQs8%3d&risl=&pid=ImgRaw&r=0', N'国博"文物医院"首次向公众开放，展示文物修复工作的过程与技术。', N'<p>2023年7月18日，中国国家博物馆举办了"文物医院开放日"活动，这是国博文物保护修复中心首次大规模向公众开放，吸引了众多文物爱好者参观。</p><p>活动当天，国博文物保护修复中心的专家们向参观者展示了陶瓷、青铜、书画、纺织品等不同类型文物的修复工作流程和技术方法。参观者不仅可以近距离观察文物修复的过程，还有机会参与简单的文物保护实践活动，亲身体验文物修复工作的专业性和复杂性。</p><p>国博文物保护部专家表示，举办此次开放日活动，旨在向公众普及文物保护知识，增强公众的文物保护意识。未来，国博计划定期举办类似活动，让更多人了解和关注文物保护工作。</p>', N'公共活动', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

INSERT INTO [dbo].[news] ([id], [title], [date], [image], [summary], [content], [category], [created_at], [updated_at]) VALUES (6, N'国博与大英博物馆联合举办"世界文明对话"展', N'2023-06-01', N'https://www.mct.gov.cn/whzx/tpxw/201703/W020171202505528013189.jpg', N'国博与大英博物馆联合举办"世界文明对话"展，展示人类文明的多样性与交流互鉴。', N'<p>中国国家博物馆与英国大英博物馆于2023年6月1日联合举办"世界文明对话"展览，这是两家世界级博物馆首次大规模合作。展览精选了两馆馆藏的120余件珍贵文物，展示了亚洲、欧洲、非洲、美洲等不同地区的文明成就及其交流互鉴。</p><p>展览分为"文明起源"、"文明交流"、"文明互鉴"三个主题单元，通过对比展示不同文明在艺术、科技、宗教、生活等方面的异同，揭示人类文明发展的共同规律和独特魅力。展品年代从公元前3000年到19世纪，类型包括陶器、青铜器、金银器、雕塑、绘画等。</p><p>国博馆长在开幕式上表示，此次展览旨在通过文物对话促进文明互鉴，展示人类文明的多样性与共同价值，为构建人类命运共同体提供文化支撑。展览将持续至2023年9月1日。</p>', N'国际合作', N'2025-08-04 20:16:29', N'2025-08-04 20:16:29');

SET IDENTITY_INSERT [dbo].[news] OFF;
GO


-- ========== 展览预约表 exhibition_reservations ==========
CREATE TABLE [dbo].[exhibition_reservations] (
    [id]               bigint IDENTITY(1,1) NOT NULL,
    [user_id]          bigint NOT NULL,                          -- 用户ID
    [exhibition_id]    bigint NOT NULL,                          -- 展览ID
    [reservation_date] date NOT NULL,                            -- 预约参观日期
    [visitors]         int NULL DEFAULT (1),                     -- 参观人数
    [status]           nvarchar(50) NULL DEFAULT (N'confirmed'), -- 预约状态(confirmed:已确认, cancelled:已取消)
    [created_at]       datetime2 NULL DEFAULT (SYSDATETIME()),   -- 预约时间
    [updated_at]       datetime2 NULL DEFAULT (SYSDATETIME()),   -- 更新时间
    CONSTRAINT [PK_exhibition_reservations] PRIMARY KEY CLUSTERED ([id]),
    CONSTRAINT [fk_er_exhibition_id] FOREIGN KEY ([exhibition_id]) REFERENCES [dbo].[exhibitions]([id]) ON DELETE CASCADE,
    CONSTRAINT [fk_er_user_id] FOREIGN KEY ([user_id]) REFERENCES [dbo].[users]([id]) ON DELETE CASCADE
);
GO
CREATE INDEX [idx_user_id]          ON [dbo].[exhibition_reservations]([user_id]);
CREATE INDEX [idx_exhibition_id]    ON [dbo].[exhibition_reservations]([exhibition_id]);
CREATE INDEX [idx_reservation_date] ON [dbo].[exhibition_reservations]([reservation_date]);
CREATE INDEX [idx_status]           ON [dbo].[exhibition_reservations]([status]);
GO

-- ---------- 数据：exhibition_reservations ----------

SET IDENTITY_INSERT [dbo].[exhibition_reservations] ON;

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (1, 1, 1, N'2024-01-15', 1, N'confirmed', N'2025-08-04 20:16:30', N'2025-08-04 20:16:30');

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (2, 2, 5, N'2024-01-20', 2, N'confirmed', N'2025-08-04 20:16:30', N'2025-08-04 20:16:30');

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (3, 2, 6, N'2024-01-25', 1, N'confirmed', N'2025-08-04 20:16:30', N'2025-08-04 20:16:30');

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (4, 1, 6, N'2025-08-20', 1, N'cancelled', N'2025-08-05 01:26:23', N'2025-08-05 01:26:51');

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (6, 3, 6, N'2025-08-24', 2, N'confirmed', N'2025-08-05 02:47:33', N'2025-08-05 02:47:33');

INSERT INTO [dbo].[exhibition_reservations] ([id], [user_id], [exhibition_id], [reservation_date], [visitors], [status], [created_at], [updated_at]) VALUES (7, 1, 7, N'2025-09-22', 1, N'cancelled', N'2025-09-18 20:14:53', N'2025-09-18 20:18:48');

SET IDENTITY_INSERT [dbo].[exhibition_reservations] OFF;
GO


-- ========== 用户文物收藏关联表 user_collection_favorites ==========
CREATE TABLE [dbo].[user_collection_favorites] (
    [id]            bigint IDENTITY(1,1) NOT NULL,
    [user_id]       bigint NOT NULL,                        -- 用户ID
    [collection_id] bigint NOT NULL,                        -- 文物ID
    [created_at]    datetime2 NULL DEFAULT (SYSDATETIME()), -- 收藏时间
    CONSTRAINT [PK_user_collection_favorites] PRIMARY KEY CLUSTERED ([id]),
    CONSTRAINT [uk_user_collection] UNIQUE NONCLUSTERED ([user_id], [collection_id]),
    CONSTRAINT [fk_ucf_collection_id] FOREIGN KEY ([collection_id]) REFERENCES [dbo].[collections]([id]) ON DELETE CASCADE,
    CONSTRAINT [fk_ucf_user_id] FOREIGN KEY ([user_id]) REFERENCES [dbo].[users]([id]) ON DELETE CASCADE
);
GO
CREATE INDEX [idx_user_id]       ON [dbo].[user_collection_favorites]([user_id]);
CREATE INDEX [idx_collection_id] ON [dbo].[user_collection_favorites]([collection_id]);
GO

-- ---------- 数据：user_collection_favorites ----------

SET IDENTITY_INSERT [dbo].[user_collection_favorites] ON;

INSERT INTO [dbo].[user_collection_favorites] ([id], [user_id], [collection_id], [created_at]) VALUES (1, 1, 1, N'2025-08-04 20:16:30');

INSERT INTO [dbo].[user_collection_favorites] ([id], [user_id], [collection_id], [created_at]) VALUES (3, 1, 11, N'2025-08-04 20:16:30');

INSERT INTO [dbo].[user_collection_favorites] ([id], [user_id], [collection_id], [created_at]) VALUES (4, 1, 5, N'2025-08-05 01:11:25');

INSERT INTO [dbo].[user_collection_favorites] ([id], [user_id], [collection_id], [created_at]) VALUES (8, 1, 6, N'2025-08-05 01:22:01');

INSERT INTO [dbo].[user_collection_favorites] ([id], [user_id], [collection_id], [created_at]) VALUES (9, 3, 9, N'2025-08-05 02:48:26');

SET IDENTITY_INSERT [dbo].[user_collection_favorites] OFF;
GO


-- ========== 用户展览收藏关联表 user_exhibition_favorites ==========
CREATE TABLE [dbo].[user_exhibition_favorites] (
    [id]            bigint IDENTITY(1,1) NOT NULL,
    [user_id]       bigint NOT NULL,                        -- 用户ID
    [exhibition_id] bigint NOT NULL,                        -- 展览ID
    [created_at]    datetime2 NULL DEFAULT (SYSDATETIME()), -- 收藏时间
    CONSTRAINT [PK_user_exhibition_favorites] PRIMARY KEY CLUSTERED ([id]),
    CONSTRAINT [uk_user_exhibition] UNIQUE NONCLUSTERED ([user_id], [exhibition_id]),
    CONSTRAINT [fk_uef_exhibition_id] FOREIGN KEY ([exhibition_id]) REFERENCES [dbo].[exhibitions]([id]) ON DELETE CASCADE,
    CONSTRAINT [fk_uef_user_id] FOREIGN KEY ([user_id]) REFERENCES [dbo].[users]([id]) ON DELETE CASCADE
);
GO
CREATE INDEX [idx_user_id]       ON [dbo].[user_exhibition_favorites]([user_id]);
CREATE INDEX [idx_exhibition_id] ON [dbo].[user_exhibition_favorites]([exhibition_id]);
GO

-- ---------- 数据：user_exhibition_favorites ----------

SET IDENTITY_INSERT [dbo].[user_exhibition_favorites] ON;

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (1, 2, 1, N'2025-08-04 20:16:30');

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (2, 2, 5, N'2025-08-04 20:16:30');

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (4, 1, 6, N'2025-08-05 01:22:27');

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (5, 1, 8, N'2025-08-05 01:22:34');

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (6, 1, 7, N'2025-08-05 01:27:05');

INSERT INTO [dbo].[user_exhibition_favorites] ([id], [user_id], [exhibition_id], [created_at]) VALUES (7, 3, 6, N'2025-08-05 02:47:37');

SET IDENTITY_INSERT [dbo].[user_exhibition_favorites] OFF;
GO


-- ========== 视图 view_collection_details ==========
CREATE VIEW [dbo].[view_collection_details] AS
SELECT
    c.[id] AS [id],
    c.[category] AS [category],
    c.[name] AS [name],
    c.[dynasty] AS [dynasty],
    c.[year] AS [year],
    c.[image] AS [image],
    c.[description] AS [description],
    c.[material] AS [material],
    c.[size] AS [size],
    c.[location] AS [location],
    c.[created_at] AS [created_at],
    c.[updated_at] AS [updated_at],
    COUNT(ucf.[user_id]) AS [favorite_count]
FROM [dbo].[collections] AS c
LEFT JOIN [dbo].[user_collection_favorites] AS ucf ON c.[id] = ucf.[collection_id]
GROUP BY
    c.[id], c.[category], c.[name], c.[dynasty], c.[year], c.[image],
    c.[description], c.[material], c.[size], c.[location], c.[created_at], c.[updated_at];
GO

-- ========== 视图 view_exhibition_details ==========
CREATE VIEW [dbo].[view_exhibition_details] AS
SELECT
    e.[id] AS [id],
    e.[title] AS [title],
    e.[subtitle] AS [subtitle],
    e.[period] AS [period],
    e.[location] AS [location],
    e.[image] AS [image],
    e.[description] AS [description],
    e.[highlights] AS [highlights],
    e.[start_date] AS [start_date],
    e.[end_date] AS [end_date],
    e.[is_active] AS [is_active],
    e.[created_at] AS [created_at],
    e.[updated_at] AS [updated_at],
    COUNT(DISTINCT uef.[user_id]) AS [favorite_count],
    COUNT(DISTINCT er.[user_id]) AS [reservation_count],
    SUM(er.[visitors]) AS [total_visitors]
FROM [dbo].[exhibitions] AS e
LEFT JOIN [dbo].[user_exhibition_favorites] AS uef ON e.[id] = uef.[exhibition_id]
LEFT JOIN [dbo].[exhibition_reservations] AS er ON e.[id] = er.[exhibition_id] AND er.[status] = N'confirmed'
GROUP BY
    e.[id], e.[title], e.[subtitle], e.[period], e.[location], e.[image],
    e.[description], e.[highlights], e.[start_date], e.[end_date], e.[is_active],
    e.[created_at], e.[updated_at];
GO