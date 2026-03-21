const interviewservice=require("../service/ai.service");
const pdfParse=require('pdf-parse');
const { generateInterviewReport}=require("../service/ai.service");
const interviewReportModel=require("../model/interviewReport.model");

async function generateReport(req,res){
  const resumeFile=req.file;
  const resumeContent=await pdfParse(req.file.buffer);
  const{jobDescription,selfDescription}=req.body;

  const interviewReportByAi=await generateInterviewReport({
    resume:resumeContent.text,
    jobDescription,
    selfDescription
  });

  const  interviewReport=await interviewReportModel.create({
    user:req.user._id,
    resume:resumeContent.text,
    jobDescription,
    selfDescription,
...interviewReportByAi

})


res.status(200).json({message:"Interview report generated successfully",interviewReport})


}






             
module.exports={generateReport}