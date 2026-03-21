const usermodel=require('../model/user.model');
const bcrypt=require('bcrypt');
const jwt=require('jsonwebtoken');
const blacklistmodel=require('../model/blacklist.model');

async function registerUserController(req, res) {
  try {
    const { username, email, password } = req.body;

    console.log("Register body:", req.body); // 🔥 debug

    // validation
    if (!username || !password || !email) {
      return res.status(400).json({
        message: "Please provide username, email and password"
      });
    }

    // check existing user
    const isUserexist = await usermodel.findOne({
      $or: [{ username }, { email }]
    });

    if (isUserexist) {
      return res.status(400).json({
        message: "Account already exists"
      });
    }

    // hash password
    const hash = await bcrypt.hash(password, 10);

    // create user
    const user = await usermodel.create({
      username,
      email,
      password: hash
    });

    console.log("User saved:", user); // 🔥 VERY IMPORTANT

    // generate token
    const token = jwt.sign(
      {
        id: user._id,
        username: user.username,
      },
      process.env.JWT_SECRET,
      { expiresIn: "1d" }
    );

    // set cookie (FIXED)
    res.cookie("token", token, {
      httpOnly: true,
      secure: false,
      sameSite: "lax"
    });

    // response
    res.status(201).json({
      message: "User registered successfully",
      user: {
        id: user._id,
        username: user.username,
        email: user.email
      }
    });

  } catch (error) {
    console.log("🔥 REGISTER ERROR:", error); // 🔥 MUST
    res.status(500).json({ message: "Server error" });
  }
}

async function loginUserController(req, res) {
  try {
    const { email, password } = req.body;

    console.log("Request body:", req.body); // 🔥 debug

    const user = await usermodel.findOne({ email });
    console.log("User found:", user); // 🔥 debug

    if (!user) {
      return res.status(400).json({ message: "Invalid email or password" });
    }

    const isPasswordValid = await bcrypt.compare(password, user.password);
    console.log("Password match:", isPasswordValid); // 🔥 debug

    const token = jwt.sign(
      {
        id: user._id,
        username: user.username,
      },
      process.env.JWT_SECRET
    );

    res.cookie("token", token, {
      httpOnly: true,
      secure: false,
      sameSite: "lax"
    });

    res.status(200).json({
      message: "User logged in successfully",
      user: {
        id: user._id,
        username: user.username,
        email: user.email
      }
    });

  } catch (error) {
    console.log("🔥 LOGIN ERROR:", error); // VERY IMPORTANT
    res.status(500).json({ message: "Server error" });
  }
}

//logout use controller

async function logoutcontroller(req,res){

const token=req.cookies.token;

if(token){
    await blacklistmodel.create({token});
}

res.clearCookie("token");

res.status(200).json({
    message:"User logout successfully"
});
}


async function getme(req,res){

    const  user=  await usermodel.findById( req.user.id);


    res.status(200).json({
        message:"user created successfully",
        user:{
            id:user._id,
            user:user.username,
            email:user.email
        }
    })


}


module.exports={

    registerUserController,
    loginUserController,
    logoutcontroller,
    getme
}
