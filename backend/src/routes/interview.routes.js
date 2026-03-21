const express=require('express');
const authMiddleware=require("../middleware/auth.middleware");
const interviewRouter=express.Router();
const {upload}=require("../middleware/file.middleware");
const interviewController=require("../controller/interview.controller");
interviewRouter.post("/generateReport", upload.single("resume"), interviewController.generateReport);



module.exports=interviewRouter;