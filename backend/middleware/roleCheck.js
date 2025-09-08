// middleware/roleCheck.js
module.exports = function requiredRole(...allowed) {
  return (req, res, next) => {
    const role = req.header('X-USER-ROLE');
    if(!role || !allowed.some(a => a.toUpperCase() === role.toUpperCase())) {
      return res.status(403).json({ message: 'Forbidden: insufficient role' });
    }
    next();
  };
};
