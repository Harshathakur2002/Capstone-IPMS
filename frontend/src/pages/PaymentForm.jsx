import React, {useState} from 'react'
import api from '../api/api'

export default function PaymentForm(){
  const [policyId,setPolicyId]=useState('')
  const [amount,setAmount]=useState('')
  const [simulate,setSimulate]=useState('success')
  const [result, setResult] = useState(null)

  const submit = async e => {
    e.preventDefault()
    const res = await api.post('/payments/process', { policyId:Number(policyId), amount: Number(amount), simulate })
    setResult(res.data.data)
  }

  return (
    <form onSubmit={submit}>
      <h3>Process Payment (mock)</h3>
      <div><label>Policy ID</label><input value={policyId} onChange={e=>setPolicyId(e.target.value)} /></div>
      <div><label>Amount</label><input value={amount} onChange={e=>setAmount(e.target.value)} /></div>
      <div><label>Simulate</label>
        <select value={simulate} onChange={e=>setSimulate(e.target.value)}>
          <option value="success">Success</option>
          <option value="fail">Fail</option>
          <option value="random">Random/Deterministic</option>
        </select>
      </div>
      <button className="btn" type="submit">Process</button>
      {result && <div className="small">Result: {JSON.stringify(result)}</div>}
    </form>
  )
}
