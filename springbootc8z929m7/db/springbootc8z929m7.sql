-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: springbootc8z929m7
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `springbootc8z929m7`
--

/*!40000 DROP DATABASE IF EXISTS `springbootc8z929m7`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `springbootc8z929m7` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `springbootc8z929m7`;

--
-- Table structure for table `aboutus`
--

DROP TABLE IF EXISTS `aboutus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `aboutus` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `subtitle` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '副标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `picture1` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片1',
  `picture2` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片2',
  `picture3` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片3',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='关于我们';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aboutus`
--

LOCK TABLES `aboutus` WRITE;
/*!40000 ALTER TABLE `aboutus` DISABLE KEYS */;
INSERT INTO `aboutus` VALUES (1,'2025-04-12 14:51:59','关于我们','ABOUT US','当你设想门外是寒冷可怕的世界时，你还应该开门出去看看，是否真的如此。如果你有信心，你对前途就不犹豫了。如果你有勇气，你就不怕前途是否有困难或危险了每个人心中都应有两盏灯，一盏是希望的灯，一盏是勇气的灯。有了这两盏灯，我们就不怕海上的黑暗和风涛的险恶了。人的一生很像是在雾中行走。远远望去，只是迷蒙一片，辨不出方向和吉凶。可是，当你鼓起勇气，放下恐惧和怀疑，一步一步向前走去的时候，你就会发现，每走一步，你都能把下一步路看得清楚一点。“往前走，别站在远远的地方观望！”你就可以找到你的方向。','upload/aboutus_picture1.jpg','upload/aboutus_picture2.jpg','upload/aboutus_picture3.jpg');
/*!40000 ALTER TABLE `aboutus` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL),(2,'picture2','upload/picture2.jpg',NULL),(3,'picture3','upload/picture3.jpg',NULL);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dizhi`
--

DROP TABLE IF EXISTS `dizhi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dizhi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gongweibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工位编号',
  `ipdizhi` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'ip地址',
  `zhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '使用者',
  `fenpeishijian` date DEFAULT NULL COMMENT '分配时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='地址';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dizhi`
--

LOCK TABLES `dizhi` WRITE;
/*!40000 ALTER TABLE `dizhi` DISABLE KEYS */;
INSERT INTO `dizhi` VALUES (1,'2025-04-12 14:51:58','工位编号1','ip地址1','已用','用户账号1','使用者1','2025-04-12'),(2,'2025-04-12 14:51:58','工位编号2','ip地址2','已用','用户账号2','使用者2','2025-04-12'),(3,'2025-04-12 14:51:59','工位编号3','ip地址3','已用','用户账号3','使用者3','2025-04-12'),(4,'2025-04-12 14:51:59','工位编号4','ip地址4','已用','用户账号4','使用者4','2025-04-12'),(5,'2025-04-12 14:51:59','工位编号5','ip地址5','已用','用户账号5','使用者5','2025-04-12'),(6,'2025-04-12 14:51:59','工位编号6','ip地址6','已用','用户账号6','使用者6','2025-04-12'),(7,'2025-04-12 14:51:59','工位编号7','ip地址7','已用','用户账号7','使用者7','2025-04-12'),(8,'2025-04-12 14:51:59','工位编号8','ip地址8','已用','用户账号8','使用者8','2025-04-12'),(9,'2025-04-12 14:58:50','工位编号7','127.0.0.1','未用','用户账号2','用户姓名2','2025-04-12');
/*!40000 ALTER TABLE `dizhi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `gongwei`
--

DROP TABLE IF EXISTS `gongwei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `gongwei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gongweibianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工位编号',
  `loudong` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '楼栋',
  `louceng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '楼层',
  `fangjianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '房间号',
  `gongweimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工位名称',
  `jiaohuanjimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '绑定交换机',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='工位';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `gongwei`
--

LOCK TABLES `gongwei` WRITE;
/*!40000 ALTER TABLE `gongwei` DISABLE KEYS */;
INSERT INTO `gongwei` VALUES (1,'2025-04-12 14:51:58','工位编号1','楼栋1','楼层1','房间号1','工位名称1','绑定交换机1'),(2,'2025-04-12 14:51:58','工位编号2','楼栋2','楼层2','房间号2','工位名称2','绑定交换机2'),(3,'2025-04-12 14:51:58','工位编号3','楼栋3','楼层3','房间号3','工位名称3','绑定交换机3'),(4,'2025-04-12 14:51:58','工位编号4','楼栋4','楼层4','房间号4','工位名称4','绑定交换机4'),(5,'2025-04-12 14:51:58','工位编号5','楼栋5','楼层5','房间号5','工位名称5','绑定交换机5'),(6,'2025-04-12 14:51:58','工位编号6','楼栋6','楼层6','房间号6','工位名称6','绑定交换机6'),(7,'2025-04-12 14:51:58','工位编号7','楼栋7','楼层7','房间号7','工位名称7','绑定交换机7'),(8,'2025-04-12 14:51:58','工位编号8','楼栋8','楼层8','房间号8','工位名称8','绑定交换机8');
/*!40000 ALTER TABLE `gongwei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiaohuanji`
--

DROP TABLE IF EXISTS `jiaohuanji`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiaohuanji` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiaohuanjimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '交换机名称',
  `xinghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '型号',
  `luyouqimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所属路由器',
  `wangguandizhi` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '网关地址',
  `duankoushuliang` int(11) NOT NULL COMMENT '端口数量',
  `geduankoumingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '各端口名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='交换机';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiaohuanji`
--

LOCK TABLES `jiaohuanji` WRITE;
/*!40000 ALTER TABLE `jiaohuanji` DISABLE KEYS */;
INSERT INTO `jiaohuanji` VALUES (1,'2025-04-12 14:51:58','交换机名称1','型号1','所属路由器1','网关地址1',1,'A4楼-112房间-端口1'),(2,'2025-04-12 14:51:58','交换机名称2','型号2','所属路由器2','网关地址2',2,'A4楼-112房间-端口1'),(3,'2025-04-12 14:51:58','交换机名称3','型号3','所属路由器3','网关地址3',3,'A4楼-112房间-端口1'),(4,'2025-04-12 14:51:58','交换机名称4','型号4','所属路由器4','网关地址4',4,'A4楼-112房间-端口1'),(5,'2025-04-12 14:51:58','交换机名称5','型号5','所属路由器5','网关地址5',5,'A4楼-112房间-端口1'),(6,'2025-04-12 14:51:58','交换机名称6','型号6','所属路由器6','网关地址6',6,'A4楼-112房间-端口1'),(7,'2025-04-12 14:51:58','交换机名称7','型号7','所属路由器7','网关地址7',7,'A4楼-112房间-端口1'),(8,'2025-04-12 14:51:58','交换机名称8','型号8','所属路由器8','网关地址8',8,'A4楼-112房间-端口1');
/*!40000 ALTER TABLE `jiaohuanji` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `luyouqi`
--

DROP TABLE IF EXISTS `luyouqi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `luyouqi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `luyouqimingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '路由器名称',
  `xinghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `suoshuweizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '所属位置',
  `duankoushuliang` int(11) DEFAULT NULL COMMENT '端口数量',
  `wangguandizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '网关地址',
  `qishidizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '起始地址',
  `jieshudizhi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '结束地址',
  `dns` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'DNS',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='路由器';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `luyouqi`
--

LOCK TABLES `luyouqi` WRITE;
/*!40000 ALTER TABLE `luyouqi` DISABLE KEYS */;
INSERT INTO `luyouqi` VALUES (1,'2025-04-12 14:51:58','路由器名称1','型号1','所属位置1',1,'网关地址1','起始地址1','结束地址1','DNS1'),(2,'2025-04-12 14:51:58','路由器名称2','型号2','所属位置2',2,'网关地址2','起始地址2','结束地址2','DNS2'),(3,'2025-04-12 14:51:58','路由器名称3','型号3','所属位置3',3,'网关地址3','起始地址3','结束地址3','DNS3'),(4,'2025-04-12 14:51:58','路由器名称4','型号4','所属位置4',4,'网关地址4','起始地址4','结束地址4','DNS4'),(5,'2025-04-12 14:51:58','路由器名称5','型号5','所属位置5',5,'网关地址5','起始地址5','结束地址5','DNS5'),(6,'2025-04-12 14:51:58','路由器名称6','型号6','所属位置6',6,'网关地址6','起始地址6','结束地址6','DNS6'),(7,'2025-04-12 14:51:58','路由器名称7','型号7','所属位置7',7,'网关地址7','起始地址7','结束地址7','DNS7'),(8,'2025-04-12 14:51:58','路由器名称8','型号8','所属位置8',8,'网关地址8','起始地址8','结束地址8','DNS8');
/*!40000 ALTER TABLE `luyouqi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','kb1qner2g3213rapddsjtx8c2uos7uk3','2025-04-12 14:57:58','2025-04-12 16:02:51'),(2,12,'用户账号2','yonghu','用户','mn75gqaiggovpk33asm2wmgsnfzhok54','2025-04-12 14:58:13','2025-04-12 15:58:13');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `image` varchar(200) DEFAULT NULL COMMENT '头像',
  `role` varchar(100) DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'admin','admin','upload/image1.jpg','管理员','2025-04-12 14:51:59');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yonghuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `yonghuxingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `nianling` int(11) DEFAULT NULL COMMENT '年龄',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '头像',
  `yonghushouji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户手机',
  PRIMARY KEY (`id`),
  UNIQUE KEY `yonghuzhanghao` (`yonghuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2025-04-12 14:51:58','用户账号1','e10adc3949ba59abbe56e057f20f883e','用户姓名1','男',1,'upload/yonghu_touxiang1.jpg','13823888881'),(12,'2025-04-12 14:51:58','用户账号2','e10adc3949ba59abbe56e057f20f883e','用户姓名2','男',2,'upload/yonghu_touxiang2.jpg','13823888882'),(13,'2025-04-12 14:51:58','用户账号3','e10adc3949ba59abbe56e057f20f883e','用户姓名3','男',3,'upload/yonghu_touxiang3.jpg','13823888883'),(14,'2025-04-12 14:51:58','用户账号4','e10adc3949ba59abbe56e057f20f883e','用户姓名4','男',4,'upload/yonghu_touxiang4.jpg','13823888884'),(15,'2025-04-12 14:51:58','用户账号5','e10adc3949ba59abbe56e057f20f883e','用户姓名5','男',5,'upload/yonghu_touxiang5.jpg','13823888885'),(16,'2025-04-12 14:51:58','用户账号6','e10adc3949ba59abbe56e057f20f883e','用户姓名6','男',6,'upload/yonghu_touxiang6.jpg','13823888886'),(17,'2025-04-12 14:51:58','用户账号7','e10adc3949ba59abbe56e057f20f883e','用户姓名7','男',7,'upload/yonghu_touxiang7.jpg','13823888887'),(18,'2025-04-12 14:51:58','用户账号8','e10adc3949ba59abbe56e057f20f883e','用户姓名8','男',8,'upload/yonghu_touxiang8.jpg','13823888888');
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-04-13 18:56:56
