/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80011
 Source Host           : localhost:3306
 Source Schema         : museum_db

 Target Server Type    : MySQL
 Target Server Version : 80011
 File Encoding         : 65001

 Date: 18/09/2025 20:47:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for collections
-- ----------------------------
DROP TABLE IF EXISTS `collections`;
CREATE TABLE `collections`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '分类',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '文物名称',
  `dynasty` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '朝代',
  `year` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '年代',
  `image` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '描述',
  `material` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '材质',
  `size` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '尺寸',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展厅位置',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_category`(`category`) USING BTREE,
  INDEX `idx_dynasty`(`dynasty`) USING BTREE,
  INDEX `idx_name`(`name`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文物表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of collections
-- ----------------------------
INSERT INTO `collections` VALUES (1, '考古发掘品', '司母戊鼎', '商代晚期', '公元前13世纪', 'https://ts1.tc.mm.bing.net/th/id/R-C.a79b3ac48abfe6e4fa1d1884ce237fa5?rik=ep7i5qSvN6Me%2bg&riu=http%3a%2f%2fhndingdu.com%2fuploads%2feditor%2f20200810%2f1597030163761916.jpg&ehk=jnXNsljirTQ2TLH%2biVfaV5dnhjlXbcBdZ4aWozQIbKk%3d&risl=&pid=ImgRaw&r=0', '司母戊鼎，中国商代晚期青铜器，为后母戊鼎或后母癸鼎。司母戊鼎是商代铸造的一座铜鼎，高133厘米，重达832.84千克，是中国现存最大的青铜器。出土于中国河南安阳，现收藏于中国国家博物馆。', '青铜', '高133厘米，宽110厘米，重832.84千克', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (2, '青铜文物', '毛公鼎', '西周晚期', '公元前9世纪', 'https://ts1.tc.mm.bing.net/th/id/R-C.4024726af055f89f2fc554649d2f9057?rik=ml8JkuXOgJDTCQ&riu=http%3a%2f%2fn.sinaimg.cn%2fsinacn20%2f91%2fw449h442%2f20180328%2fead5-fysqfni0737882.jpg&ehk=77bq%2bK4j%2bJazT8PEvT2fbHHTfRo0RhMT0kXi%2fT7qxlg%3d&risl=&pid=ImgRaw&r=0', '毛公鼎，西周晚期青铜器，为周宣王时器物。通高53.8厘米，口径47.9厘米，重34.6千克。鼎内铸有铭文497字，是中国目前所知最长的西周青铜器铭文，对研究西周历史有重要价值。', '青铜', '高53.8厘米，口径47.9厘米，重34.6千克', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (3, '国宝文物', '中山王鼎', '战国', '公元前4世纪', 'https://tse1-mm.cn.bing.net/th/id/OIP-C.Nuj-yrCTcSb3G3xSuZaMrAHaFj?rs=1&pid=ImgDetMain', '中山王鼎，战国时期中山国青铜器，1977年河北平山县三汲村战国墓出土。为战国时期中山国国王器物，鼎高59厘米，口径62厘米，重达86千克。', '青铜', '高59厘米，口径62厘米，重86千克', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (4, '传世品', '云纹铜禁', '商代', '公元前16-11世纪', 'https://tse2-mm.cn.bing.net/th/id/OIP-C.EGrzZ3K6lG9kSdNICqpXfAHaFs?rs=1&pid=ImgDetMain', '云纹铜禁是商代青铜器，造型独特，纹饰精美。器身饰有云纹图案，具有很高的艺术价值和历史价值。', '青铜', '高42厘米，重25千克', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (5, '货币', '开元通宝888', '唐代', '公元621年', 'https://tse1-mm.cn.bing.net/th/id/OIP-C.66eAkMHhNU1ET-nEFq7ffQHaHa?rs=1&pid=ImgDetMain', '开元通宝是唐高祖武德四年（621年）开始铸造的钱币，是中国历史上使用时间最长的钱币之一，对后世钱币的铸造产生了深远影响。', '青铜', '直径2.4厘米', '二层展厅', '2025-08-04 20:16:29', '2025-09-18 12:25:47');
INSERT INTO `collections` VALUES (6, '民族民俗文物', '十二生肖铜像', '清代', '公元1860年', 'https://tse2.mm.bing.net/th/id/OIP.k1bI2AaQ9Nsw7BK7z9nNHwHaGo?rs=1&pid=ImgDetMain&o=7&rm=3', '清代十二生肖铜像，原为圆明园海晏堂喷泉装饰，1860年被掠夺至海外，目前部分已回归祖国。十二生肖铜像体现了中国传统文化与西方艺术的融合。', '青铜', '高约45厘米', '二层展厅', '2025-08-04 20:16:29', '2025-08-04 22:31:52');
INSERT INTO `collections` VALUES (7, '古籍善本', '四库全书', '清代', '公元1782年', 'https://tse2-mm.cn.bing.net/th/id/OIP-C.6lIS9if1H_n8oEsroYYauAHaET?rs=1&pid=ImgDetMain', '四库全书是清乾隆年间编纂的大型丛书，共收录3500余种古籍，7.9万卷，是中国古代最大的丛书，也是中华文化宝库中的瑰宝。', '纸质', '高27厘米，宽17厘米', '三层展厅', '2025-08-04 20:16:29', '2025-08-04 22:31:10');
INSERT INTO `collections` VALUES (8, '外国文物', '希腊陶罐', '古希腊', '公元前5世纪', 'https://tse2-mm.cn.bing.net/th/id/OIP-C.y9LahzByT8iwQPprDvoDDwHaHp?rs=1&pid=ImgDetMain', '古希腊黑绘陶罐，是古希腊陶艺的代表作品，罐身绘有希腊神话场景，具有重要的艺术价值和历史价值。', '陶器', '高35厘米', '四层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (9, '艺术品', '千里江山图', '北宋', '公元11世纪', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.pWtbhwgBA8_Z_qDAYOihwgHaFj?rs=1&pid=ImgDetMain', '《千里江山图》是北宋画家王希孟创作的青绿山水画，全长11.9米，是中国十大传世名画之一，被誉为中国山水画的巅峰之作。', '绢本设色', '长11.9米，高51.5厘米', '三层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (10, '考古发掘品', '马踏飞燕', '东汉', '公元2世纪', 'https://tse3-mm.cn.bing.net/th/id/OIP-C.Ke4KdYMlIsMewLxCxRji-QHaFq?rs=1&pid=ImgDetMain', '马踏飞燕，又称\"马超龙雀\"，是1969年在甘肃武威雷台汉墓出土的东汉青铜器，被誉为\"中国旅游标志\"，展现了汉代工匠的高超技艺。', '青铜', '高34.5厘米，长45厘米', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (11, '青铜文物', '曾侯乙编钟', '战国', '公元前5世纪', 'https://tse3-mm.cn.bing.net/th/id/OIP-C.Du-GcSpYRzV9dMC9nwRJzAHaE8?rs=1&pid=ImgDetMain', '曾侯乙编钟是1978年在湖北随县曾侯乙墓出土的战国时期乐器，共65件，是中国出土的规模最大、保存最完整的古代编钟，被誉为\"中华第一国宝\"。', '青铜', '最大钟高153.4厘米，重203.6千克', '特展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `collections` VALUES (12, '传世品', '大克鼎', '西周', '公元前11-10世纪', 'https://ts1.tc.mm.bing.net/th/id/R-C.c18b162c833c3b636de70db582456dc8?rik=UQ4b5akS5EVRLg&riu=http%3a%2f%2f5b0988e595225.cdn.sohucs.com%2fimages%2f20200126%2f0c4301628f4745cba5b363aad3fc01e6.jpeg&ehk=N%2b%2b0zxS5CuXm2z2YQvOUXc6iepxAjtLZokASjQ%2bxY6I%3d&risl=&pid=ImgRaw&r=0', '大克鼎是西周早期青铜器，铭文记载了周成王赏赐大克的事迹，对研究西周历史具有重要价值。', '青铜', '高44.5厘米，口径38厘米，重29.15千克', '一层展厅', '2025-08-04 20:16:29', '2025-08-04 20:16:29');

-- ----------------------------
-- Table structure for exhibition_reservations
-- ----------------------------
DROP TABLE IF EXISTS `exhibition_reservations`;
CREATE TABLE `exhibition_reservations`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `exhibition_id` bigint(20) NOT NULL COMMENT '展览ID',
  `reservation_date` date NOT NULL COMMENT '预约参观日期',
  `visitors` int(11) NULL DEFAULT 1 COMMENT '参观人数',
  `status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'confirmed' COMMENT '预约状态(confirmed:已确认, cancelled:已取消)',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '预约时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_exhibition_id`(`exhibition_id`) USING BTREE,
  INDEX `idx_reservation_date`(`reservation_date`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  CONSTRAINT `fk_er_exhibition_id` FOREIGN KEY (`exhibition_id`) REFERENCES `exhibitions` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_er_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '展览预约表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exhibition_reservations
-- ----------------------------
INSERT INTO `exhibition_reservations` VALUES (1, 1, 1, '2024-01-15', 1, 'confirmed', '2025-08-04 20:16:30', '2025-08-04 20:16:30');
INSERT INTO `exhibition_reservations` VALUES (2, 2, 5, '2024-01-20', 2, 'confirmed', '2025-08-04 20:16:30', '2025-08-04 20:16:30');
INSERT INTO `exhibition_reservations` VALUES (3, 2, 6, '2024-01-25', 1, 'confirmed', '2025-08-04 20:16:30', '2025-08-04 20:16:30');
INSERT INTO `exhibition_reservations` VALUES (4, 1, 6, '2025-08-20', 1, 'cancelled', '2025-08-05 01:26:23', '2025-08-05 01:26:51');
INSERT INTO `exhibition_reservations` VALUES (6, 3, 6, '2025-08-24', 2, 'confirmed', '2025-08-05 02:47:33', '2025-08-05 02:47:33');
INSERT INTO `exhibition_reservations` VALUES (7, 1, 7, '2025-09-22', 1, 'cancelled', '2025-09-18 20:14:53', '2025-09-18 20:18:48');

-- ----------------------------
-- Table structure for exhibitions
-- ----------------------------
DROP TABLE IF EXISTS `exhibitions`;
CREATE TABLE `exhibitions`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展览标题',
  `subtitle` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '副标题',
  `period` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展览时期',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展厅位置',
  `image` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展览图片URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '展览描述',
  `highlights` json NULL COMMENT '精选展品(JSON数组)',
  `start_date` date NOT NULL COMMENT '开始日期',
  `end_date` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '结束日期',
  `is_active` tinyint(1) NULL DEFAULT 1 COMMENT '是否活跃',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_title`(`title`) USING BTREE,
  INDEX `idx_period`(`period`) USING BTREE,
  INDEX `idx_is_active`(`is_active`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '展览表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of exhibitions
-- ----------------------------
INSERT INTO `exhibitions` VALUES (1, '古代中国666', '文明起源与早期发展', '常设展览', '南1号展厅', 'https://tse4-mm.cn.bing.net/th/id/OIP-C.ij9JEEfCpquzzoAk5Jq-CAHaFj?rs=1&pid=ImgDetMain', '展览以时间为序，展示了从旧石器时代晚期到秦统一前中国大地上的文明发展历程。通过陶器、玉器、青铜器等文物，展现了中华文明的起源与早期发展。', '[\"仰韶文化彩陶\", \"良渚文化玉器\", \"商代青铜器\", \"西周礼乐文明\"]', '2011-03-01', '长期', 1, '2025-08-04 20:16:29', '2025-08-04 21:58:39');
INSERT INTO `exhibitions` VALUES (2, '辉煌中华', '统一多民族国家的发展历程', '常设展览', '北1号展厅', 'https://pic3.zhimg.com/v2-b99f532b4060dadf6a1c99d4c3039cd4_r.jpg?source=1940ef5c', '展览以中国统一多民族国家的发展历程为主线，展示了秦汉至明清时期中国的政治、经济、文化发展以及各民族交往融合的历史。', '[\"秦始皇兵马俑\", \"汉代丝绸之路文物\", \"唐三彩\", \"宋元明清瓷器\"]', '2011-03-01', '长期', 1, '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `exhibitions` VALUES (3, '复兴之路', '中国近现代史展览', '常设展览', '南7号展厅', 'https://n.sinaimg.cn/sinacn20123/300/w1620h1080/20190904/037f-ieaiqik2941853.jpg', '展览以中国近代以来的历史进程为主线，展示了从1840年鸦片战争到中国特色社会主义新时代的历史进程，反映了中国人民为实现民族复兴而奋斗的历史。', '[\"第一次鸦片战争文物\", \"辛亥革命文物\", \"抗日战争文物\", \"建国文物\"]', '2011-03-01', '长期', 1, '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `exhibitions` VALUES (4, '中国古代书法艺术', '从甲骨文到明清书法', '临时展览', '南3号展厅', 'https://ts1.tc.mm.bing.net/th/id/R-C.e84881d7731b3332493a3009787258c6?rik=WpyaLS3SkRd%2bqw&riu=http%3a%2f%2fnwzimg.wezhan.cn%2fcontents%2fsitefiles2037%2f10188803%2fimages%2f15243444.jpg&ehk=%2fc5ZxrmYMj4M0ZPcLwTxooSJI9VPNgiKdsO0QoK48HQ%3d&risl=&pid=ImgRaw&r=0', '展览展示了中国书法艺术从甲骨文、金文到明清书法的发展历程，包括众多历代书法名家的代表作品。', '[\"甲骨文\", \"汉隶\", \"唐楷\", \"宋元明清书法\"]', '2025-08-04', '2025-08-18', 0, '2025-08-04 20:16:29', '2025-08-05 01:23:55');
INSERT INTO `exhibitions` VALUES (5, '丝绸之路文明', '东西方文化交流的见证', '临时展览', '北3号展厅', 'https://tse2-mm.cn.bing.net/th/id/OIP-C.jz-BDyIlHPcs7gvtAgkROgHaFO?rs=1&pid=ImgDetMain', '展览通过丝绸、陶瓷、金银器等文物，展示了古代丝绸之路沿线的文化交流与贸易往来，反映了东西方文明的交融互鉴。', '[\"汉唐丝绸\", \"波斯银器\", \"唐三彩骆驼\", \"丝路货币\"]', '2025-09-01', '2025-12-01', 1, '2025-08-04 20:16:29', '2025-08-05 01:24:47');
INSERT INTO `exhibitions` VALUES (6, '中华文明瑰宝', '国博馆藏精品展', '临时展览', '中央展厅', 'https://pic3.zhimg.com/v2-fc0396c5978ec60fa1058f6c804901ca_b.jpg', '展览精选国家博物馆馆藏文物精品，包括青铜器、玉器、瓷器、书画等，全面展示中华文明的辉煌成就和文化魅力。', '[\"司母戊鼎\", \"大盂鼎\", \"四羊方尊\", \"千里江山图\"]', '2025-10-01', '2025-01-01', 1, '2025-08-04 20:16:29', '2025-08-05 01:24:47');
INSERT INTO `exhibitions` VALUES (7, '燕赵文化展', '华北地区古代文明', '临时展览', '北4号展厅', 'https://ts1.tc.mm.bing.net/th/id/R-C.a8aa20d2b2ab1358518757e34e6def38?rik=hIV7xq5jOTuOHA&riu=http%3a%2f%2fwenhui.whb.cn%2fu%2fcms%2fwww%2f202106%2f1718320709i0.jpg&ehk=lwphjIvu3vvWk2wkLK1ZfEu2rP4Z5xAVmNcbGmKeDyM%3d&risl=&pid=ImgRaw&r=0', '展览展示了燕赵地区(今河北、北京、天津一带)从先秦到明清的历史文化发展，通过文物展现了该地区在中华文明发展中的重要地位。', '[\"燕国文物\", \"赵国文物\", \"中山国文物\", \"辽金文物\"]', '2025-07-01', '2025-10-01', 0, '2025-08-04 20:16:29', '2025-08-05 01:24:47');
INSERT INTO `exhibitions` VALUES (8, '中国古代绘画艺术', '从汉代到清代', '临时展览', '南5号展厅', 'https://ts1.tc.mm.bing.net/th/id/R-C.be0dd4ad7f93087bdd0d5ab89c0a1f96?rik=j9sx1Fd5rKQSoQ&riu=http%3a%2f%2fwww.goldcorn.cn%2fdata%2fallimg%2f230607%2f1_230607050116_1.jpg&ehk=XX30E9vD5rgG5tn%2fFJbUWH3OOebR2mAxN2B1fCBqN%2b4%3d&risl=&pid=ImgRaw&r=0', '展览通过精选的历代绘画作品，展示了中国绘画艺术从汉代到清代的发展历程，包括人物画、山水画、花鸟画等不同类型的代表作品。', '[\"字画\"]', '2025-01-15', '2025-04-15', 1, '2025-08-04 20:16:29', '2025-09-18 19:24:07');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新闻标题',
  `date` date NOT NULL COMMENT '发布日期',
  `image` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新闻图片URL',
  `summary` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新闻摘要',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新闻内容',
  `category` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '新闻分类',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_title`(`title`) USING BTREE,
  INDEX `idx_date`(`date`) USING BTREE,
  INDEX `idx_category`(`category`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '新闻表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (1, '中国国家博物馆联合浙江省博物馆推出\"吴越国文物特展\"', '2023-11-15', 'https://tse2-mm.cn.bing.net/th/id/OIP-C.p6H27cnI3YW1YI3QV7-nBgHaEf?rs=1&pid=ImgDetMain', '本次展览精选吴越国文物100余件，全面展示了五代十国时期吴越国的历史文化与艺术成就。', '<p>中国国家博物馆联合浙江省博物馆于2023年11月15日推出\"吴越风华——吴越国文物特展\"。本次展览精选吴越国文物100余件，全面展示了五代十国时期吴越国的历史文化与艺术成就。</p><p>吴越国(907-978年)是五代十国时期位于今浙江、上海、江苏南部和福建北部地区的割据政权，由钱镠建立。吴越国虽然存在时间不长，但在经济、文化、艺术等方面都取得了显著成就，特别是在丝织、陶瓷、书画等领域留下了许多珍贵文物。</p><p>本次展览分为\"王国兴衰\"、\"经济繁荣\"、\"文化艺术\"三个单元，通过文物展示吴越国的政治演变、经济发展和文化艺术成就。展览将持续至2024年2月15日，欢迎广大观众前来参观。</p>', '展览动态', '2025-08-04 20:16:29', '2025-09-18 19:48:41');
INSERT INTO `news` VALUES (2, '国博举办\"博物馆与青少年教育\"学术研讨会', '2023-10-20', 'https://www.mct.gov.cn/preview/whzx/zsdw/zggjbwg/202408/W020240829355484728749.jpg', '研讨会邀请国内外博物馆教育专家，探讨博物馆在青少年教育中的作用与创新方法。', '<p>2023年10月20日，中国国家博物馆举办了\"博物馆与青少年教育\"学术研讨会。来自国内外20多家博物馆和教育机构的专家学者参加了会议，共同探讨博物馆在青少年教育中的作用与创新方法。</p><p>会议围绕\"博物馆教育的理念与实践\"、\"数字技术与博物馆教育创新\"、\"博物馆与学校教育的融合\"等主题展开讨论。与会专家分享了各自机构在博物馆教育领域的实践经验和创新成果，并就如何提升博物馆教育质量、增强博物馆教育吸引力等问题进行了深入交流。</p><p>国家博物馆教育部主任表示，博物馆作为重要的社会文化教育机构，在青少年教育中具有不可替代的作用。未来，国家博物馆将进一步创新教育方式，丰富教育内容，为青少年提供更多优质的博物馆教育资源和体验。</p>', '学术活动', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `news` VALUES (3, '国博修复完成明代青花瓷器\"江山如画\"尊', '2023-09-05', 'https://p5.itc.cn/images01/20210203/a9a52941eb704975a5f98c5051797de9.png', '经过半年的精心修复，明代永乐年间的青花瓷器\"江山如画\"尊已完成修复，即将展出。', '<p>中国国家博物馆文物保护部近日宣布，经过半年的精心修复，明代永乐年间的青花瓷器\"江山如画\"尊已完成修复工作，即将在国博展出。</p><p>这件\"江山如画\"尊高58厘米，口径28厘米，为明代永乐年间景德镇御窑厂烧制的青花瓷器精品。瓷尊通体以青花绘制山水风景，笔法细腻，层次丰富，展现了明代早期青花瓷的艺术特色和烧制工艺。该瓷尊在20世纪80年代出土时已有多处破损，此次修复工作历时半年，采用了多种先进的文物修复技术。</p><p>国博文物保护部主任介绍，此次修复工作秉持\"最小干预\"原则，在保留文物原有特征的基础上，对破损部位进行了修复和加固。修复后的\"江山如画\"尊将于下月在国博\"明代御窑瓷器特展\"中展出。</p>', '文物保护', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `news` VALUES (4, '国博推出数字展览\"丝路瑰宝\"', '2023-08-15', 'https://tse3-mm.cn.bing.net/th/id/OIP-C.MExoILaqyoHuMoA1394L_wHaD0?rs=1&pid=ImgDetMain', '国博利用数字技术推出线上展览\"丝路瑰宝\"，让观众足不出户即可领略丝绸之路文化遗产。', '<p>中国国家博物馆于2023年8月15日推出数字展览\"丝路瑰宝\"，利用3D建模、VR等数字技术，全面展示丝绸之路沿线的文化遗产与文物精品。</p><p>此次数字展览精选了国博馆藏的200余件与丝绸之路相关的文物，包括丝织品、陶瓷器、金银器、玻璃器等，通过高清3D模型、全景展示等方式，让观众足不出户即可近距离欣赏这些珍贵文物。展览还融入了丝路音乐、视频解说等多媒体元素，为观众提供沉浸式的观展体验。</p><p>国博数字展览负责人表示，数字技术为博物馆展览提供了新的可能性，未来国博将继续探索数字化展览的创新方式，推出更多优质的数字文化产品。观众可通过国博官网或\"国博云展厅\"小程序参观此次数字展览。</p>', '数字展览', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `news` VALUES (5, '国博举办\"文物医院开放日\"活动', '2023-07-18', 'https://ts1.tc.mm.bing.net/th/id/R-C.7440fc55562faf82992d9b7067724d93?rik=m%2bXVYBx0fM7fDw&riu=http%3a%2f%2fwenhui.whb.cn%2fu%2fcms%2fwww%2f202306%2f21211646naaz.jpg&ehk=rDWK7kF4sMGlRdfJHlwoa2LU2RIHsgvd0rqS3CTWQs8%3d&risl=&pid=ImgRaw&r=0', '国博\"文物医院\"首次向公众开放，展示文物修复工作的过程与技术。', '<p>2023年7月18日，中国国家博物馆举办了\"文物医院开放日\"活动，这是国博文物保护修复中心首次大规模向公众开放，吸引了众多文物爱好者参观。</p><p>活动当天，国博文物保护修复中心的专家们向参观者展示了陶瓷、青铜、书画、纺织品等不同类型文物的修复工作流程和技术方法。参观者不仅可以近距离观察文物修复的过程，还有机会参与简单的文物保护实践活动，亲身体验文物修复工作的专业性和复杂性。</p><p>国博文物保护部专家表示，举办此次开放日活动，旨在向公众普及文物保护知识，增强公众的文物保护意识。未来，国博计划定期举办类似活动，让更多人了解和关注文物保护工作。</p>', '公共活动', '2025-08-04 20:16:29', '2025-08-04 20:16:29');
INSERT INTO `news` VALUES (6, '国博与大英博物馆联合举办\"世界文明对话\"展', '2023-06-01', 'https://www.mct.gov.cn/whzx/tpxw/201703/W020171202505528013189.jpg', '国博与大英博物馆联合举办\"世界文明对话\"展，展示人类文明的多样性与交流互鉴。', '<p>中国国家博物馆与英国大英博物馆于2023年6月1日联合举办\"世界文明对话\"展览，这是两家世界级博物馆首次大规模合作。展览精选了两馆馆藏的120余件珍贵文物，展示了亚洲、欧洲、非洲、美洲等不同地区的文明成就及其交流互鉴。</p><p>展览分为\"文明起源\"、\"文明交流\"、\"文明互鉴\"三个主题单元，通过对比展示不同文明在艺术、科技、宗教、生活等方面的异同，揭示人类文明发展的共同规律和独特魅力。展品年代从公元前3000年到19世纪，类型包括陶器、青铜器、金银器、雕塑、绘画等。</p><p>国博馆长在开幕式上表示，此次展览旨在通过文物对话促进文明互鉴，展示人类文明的多样性与共同价值，为构建人类命运共同体提供文化支撑。展览将持续至2023年9月1日。</p>', '国际合作', '2025-08-04 20:16:29', '2025-08-04 20:16:29');

-- ----------------------------
-- Table structure for user_collection_favorites
-- ----------------------------
DROP TABLE IF EXISTS `user_collection_favorites`;
CREATE TABLE `user_collection_favorites`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `collection_id` bigint(20) NOT NULL COMMENT '文物ID',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_collection`(`user_id`, `collection_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_collection_id`(`collection_id`) USING BTREE,
  CONSTRAINT `fk_ucf_collection_id` FOREIGN KEY (`collection_id`) REFERENCES `collections` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_ucf_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户文物收藏关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_collection_favorites
-- ----------------------------
INSERT INTO `user_collection_favorites` VALUES (1, 1, 1, '2025-08-04 20:16:30');
INSERT INTO `user_collection_favorites` VALUES (3, 1, 11, '2025-08-04 20:16:30');
INSERT INTO `user_collection_favorites` VALUES (4, 1, 5, '2025-08-05 01:11:25');
INSERT INTO `user_collection_favorites` VALUES (8, 1, 6, '2025-08-05 01:22:01');
INSERT INTO `user_collection_favorites` VALUES (9, 3, 9, '2025-08-05 02:48:26');

-- ----------------------------
-- Table structure for user_exhibition_favorites
-- ----------------------------
DROP TABLE IF EXISTS `user_exhibition_favorites`;
CREATE TABLE `user_exhibition_favorites`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `exhibition_id` bigint(20) NOT NULL COMMENT '展览ID',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_exhibition`(`user_id`, `exhibition_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_exhibition_id`(`exhibition_id`) USING BTREE,
  CONSTRAINT `fk_uef_exhibition_id` FOREIGN KEY (`exhibition_id`) REFERENCES `exhibitions` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `fk_uef_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户展览收藏关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_exhibition_favorites
-- ----------------------------
INSERT INTO `user_exhibition_favorites` VALUES (1, 2, 1, '2025-08-04 20:16:30');
INSERT INTO `user_exhibition_favorites` VALUES (2, 2, 5, '2025-08-04 20:16:30');
INSERT INTO `user_exhibition_favorites` VALUES (4, 1, 6, '2025-08-05 01:22:27');
INSERT INTO `user_exhibition_favorites` VALUES (5, 1, 8, '2025-08-05 01:22:34');
INSERT INTO `user_exhibition_favorites` VALUES (6, 1, 7, '2025-08-05 01:27:05');
INSERT INTO `user_exhibition_favorites` VALUES (7, 3, 6, '2025-08-05 02:47:37');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '邮箱',
  `avatar` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像URL',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'active' COMMENT '用户状态',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE,
  INDEX `idx_username`(`username`) USING BTREE,
  INDEX `idx_email`(`email`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, 'admin', '123456', '管理员', 'admin@museum.cn', 'https://www.keaitupian.cn/cjpic/frombd/1/253/728328963/1751682274.jpg', '2025-08-04 20:16:29', '2025-09-18 20:46:25', 'active');
INSERT INTO `users` VALUES (2, 'visitor', '123456', '游客', 'visitor@museum.cn', 'https://th.bing.com/th/id/R.b9f7de179b62ca7d38f1706aeaaae4c2?rik=dzdrx%2fbtaSXbng&riu=http%3a%2f%2fpic.imeitou.com%2fuploads%2fallimg%2f221008%2f8-22100Q64505-50.jpg&ehk=2oygd%2fXK1fFW5GNVsJhdlTU8EWwN2pQlJv962IEzjsI%3d&risl=&pid=ImgRaw&r=0', '2025-08-04 20:16:29', '2025-09-18 20:46:29', 'active');
INSERT INTO `users` VALUES (3, 'zhx', '123456', '一只小松鼠', '2408958888@qq.com', 'https://img.touxiangkong.com/uploads/allimg/2023021313/lusceitqja2.jpg', '2025-08-04 21:07:09', '2025-09-18 20:46:37', 'active');

-- ----------------------------
-- View structure for view_collection_details
-- ----------------------------
DROP VIEW IF EXISTS `view_collection_details`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `view_collection_details` AS select `c`.`id` AS `id`,`c`.`category` AS `category`,`c`.`name` AS `name`,`c`.`dynasty` AS `dynasty`,`c`.`year` AS `year`,`c`.`image` AS `image`,`c`.`description` AS `description`,`c`.`material` AS `material`,`c`.`size` AS `size`,`c`.`location` AS `location`,`c`.`created_at` AS `created_at`,`c`.`updated_at` AS `updated_at`,count(`ucf`.`user_id`) AS `favorite_count` from (`collections` `c` left join `user_collection_favorites` `ucf` on((`c`.`id` = `ucf`.`collection_id`))) group by `c`.`id`;

-- ----------------------------
-- View structure for view_exhibition_details
-- ----------------------------
DROP VIEW IF EXISTS `view_exhibition_details`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `view_exhibition_details` AS select `e`.`id` AS `id`,`e`.`title` AS `title`,`e`.`subtitle` AS `subtitle`,`e`.`period` AS `period`,`e`.`location` AS `location`,`e`.`image` AS `image`,`e`.`description` AS `description`,`e`.`highlights` AS `highlights`,`e`.`start_date` AS `start_date`,`e`.`end_date` AS `end_date`,`e`.`is_active` AS `is_active`,`e`.`created_at` AS `created_at`,`e`.`updated_at` AS `updated_at`,count(distinct `uef`.`user_id`) AS `favorite_count`,count(distinct `er`.`user_id`) AS `reservation_count`,sum(`er`.`visitors`) AS `total_visitors` from ((`exhibitions` `e` left join `user_exhibition_favorites` `uef` on((`e`.`id` = `uef`.`exhibition_id`))) left join `exhibition_reservations` `er` on(((`e`.`id` = `er`.`exhibition_id`) and (`er`.`status` = 'confirmed')))) group by `e`.`id`;

SET FOREIGN_KEY_CHECKS = 1;
