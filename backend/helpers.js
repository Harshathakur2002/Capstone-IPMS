// helpers.js
function calculatePremium(type, age, coverage) {
  if (!type) type = 'LIFE';
  type = type.toUpperCase();
  const baseRate = type === 'HEALTH' ? 0.02 : type === 'VEHICLE' ? 0.015 : 0.01;
  const ageFactor = (age && age > 50) ? 1.5 : 1.0;
  const premium = Math.round(coverage * baseRate * ageFactor);
  return premium;
}

function hasRole(headerRole, ...allowed) {
  if (!headerRole) return false;
  return allowed.some(r => r.toUpperCase() === headerRole.toUpperCase());
}

// export both functions as named properties
module.exports = {
  calculatePremium,
  hasRole
};
