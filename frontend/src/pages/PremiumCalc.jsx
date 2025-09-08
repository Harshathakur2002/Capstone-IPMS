import React, { useState } from 'react'

export default function PremiumCalc() {
  const [type, setType] = useState('LIFE')
  const [age, setAge] = useState(30)
  const [coverage, setCoverage] = useState(100000)
  const [result, setResult] = useState(null)

  const calcPremium = (policyType, age, coverage) => {
    let premium = 0

    switch (policyType) {
      case 'LIFE':
        premium = (coverage / 1000) * (age * 0.1)
        break
      case 'HEALTH':
        premium = (coverage / 1000) * (age * 0.2)
        break
      case 'VEHICLE':
        premium = (coverage / 1000) * 50
        break
      default:
        premium = 0
    }

    return premium.toFixed(2) // 2 decimal places
  }

  const calc = e => {
    e.preventDefault()
    const premium = calcPremium(type, age, coverage)
    setResult(premium)
  }

  return (
    <form onSubmit={calc}>
      <h3>Premium Calculator</h3>

      <div>
        <label htmlFor="policyType">Type</label>
        <select 
          id="policyType" 
          value={type} 
          onChange={e => setType(e.target.value)}
        >
          <option value="LIFE">Life</option>
          <option value="HEALTH">Health</option>
          <option value="VEHICLE">Vehicle</option>
        </select>
      </div>

      <div>
        <label htmlFor="age">Age</label>
        <input 
          id="age" 
          type="number" 
          value={age} 
          onChange={e => setAge(Number(e.target.value))} 
        />
      </div>

      <div>
        <label htmlFor="coverage">Coverage</label>
        <input 
          id="coverage" 
          type="number" 
          value={coverage} 
          onChange={e => setCoverage(Number(e.target.value))} 
        />
      </div>

      <button id="calcBtn" className="btn" type="submit">Calculate</button>

      {result !== null && (
        <div id="premiumResult" className="small">
          Estimated premium: {result}
        </div>
      )}
    </form>
  )
}
