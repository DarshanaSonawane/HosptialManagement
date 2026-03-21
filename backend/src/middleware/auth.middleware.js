const jwt = require('jsonwebtoken');

async function authUser(req, res, next) {
  try {
    const token = req.cookies.token;

    if (!token) {
      return res.status(401).json({
        message: 'Token not provided'
      });
    }

    // OPTIONAL: remove for now
    /*
    const isTokenBlacklisted = await tokenBlacklisted.findOne({ token });
    if (isTokenBlacklisted) {
      return res.status(401).json({
        message: "Token is blacklisted"
      });
    }
    */

    const decoded = jwt.verify(token, process.env.JWT_SECRET);

    req.user = decoded;
    next();

  } catch (error) {
    return res.status(401).json({
      message: "Invalid token"
    });
  }
}

module.exports = {
  authUser
};