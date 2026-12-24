create database jw;
use jw;
CREATE TABLE `学生` (
  `学号` char(10) NOT NULL COMMENT '主键',
  `姓名` varchar(20) NOT NULL COMMENT '学生姓名',
  `性别` char(2) DEFAULT NULL COMMENT '性别',
  `出生日期` date DEFAULT NULL COMMENT '出生日期',
  PRIMARY KEY (`学号`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='学生表';

CREATE TABLE `课程` (
  `课程号` char(8) NOT NULL COMMENT '主键',
  `课程名` varchar(30) NOT NULL COMMENT '课程名称',
  `学分` float NOT NULL COMMENT '学分',
  PRIMARY KEY (`课程号`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='课程表';

CREATE TABLE `选修` (
  `学号` char(10) NOT NULL COMMENT '外键，学生学号',
  `课程号` char(8) NOT NULL COMMENT '外键，课程号',
  `成绩` float DEFAULT NULL COMMENT '选修课程成绩',
  PRIMARY KEY (`学号`,`课程号`) USING BTREE,
  FOREIGN KEY (`学号`) REFERENCES `学生`(`学号`),
  FOREIGN KEY (`课程号`) REFERENCES `课程`(`课程号`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='选修表';
