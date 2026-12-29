export const propertyTypes = ['APARTMENT','HOUSE','PLOT','COMMERCIAL'];
export const purposes = ['SALE','RENT'];
export function propertyPayload(form) {
  const p = { ...form, title: form.title.trim(), description: form.description.trim(), city: form.city.trim(), locality: form.locality.trim(), address: form.address.trim(), lat: Number(form.lat), lng: Number(form.lng), bhk: Number(form.bhk), price: Number(form.price) };
  delete p.images; delete p.id; delete p.agentId; delete p.status;
  if (!p.title || !p.description || !p.city || !p.locality || !p.address) throw Error('Complete every text field.');
  if ([form.lat,form.lng,form.bhk,form.price].some(v => String(v).trim() === '') || !Number.isFinite(p.lat) || p.lat < -90 || p.lat > 90 || !Number.isFinite(p.lng) || p.lng < -180 || p.lng > 180) throw Error('Enter valid latitude (-90 to 90) and longitude (-180 to 180).');
  if (!Number.isInteger(p.bhk) || p.bhk < (['APARTMENT','HOUSE'].includes(p.type) ? 1 : 0) || !Number.isFinite(p.price) || p.price <= 0 || !propertyTypes.includes(p.type) || !purposes.includes(p.purpose)) throw Error('Enter a valid BHK, property type, purpose and positive price.');
  return p;
}
export function searchParams(form, page = 0) {
  const params = { page, size: 12, sort: form.sort || 'price,asc' };
  for (const key of ['city','locality','bhk','type','purpose','minPrice','maxPrice']) if (String(form[key] ?? '').trim() !== '') params[key] = String(form[key]).trim();
  if (params.bhk !== undefined && (!Number.isInteger(Number(params.bhk)) || Number(params.bhk) < 0)) throw Error('BHK must be a non-negative whole number.');
  for (const key of ['minPrice','maxPrice']) if (params[key] !== undefined && (!Number.isFinite(Number(params[key])) || Number(params[key]) < 0)) throw Error('Prices must be non-negative numbers.');
  if (params.minPrice !== undefined && params.maxPrice !== undefined && Number(params.minPrice) > Number(params.maxPrice)) throw Error('Minimum price cannot exceed maximum price.');
  return params;
}
export function visitTime(value, now = Date.now()) {
  if (!value || !/^\d{4}-\d{2}-\d{2}T\d{2}:(00|30)(:00)?$/.test(value)) throw Error('Choose a visit at :00 or :30 minutes (India time).');
  const indiaDate = new Date((value.length===16 ? value+':00' : value) + '+05:30');
  if (!Number.isFinite(indiaDate.getTime()) || indiaDate.getTime() <= now) throw Error('Choose a future date and time in India.');
  return value.length === 16 ? value + ':00' : value;
}
export const money = amount => Number.isFinite(Number(amount)) ? new Intl.NumberFormat('en-IN',{style:'currency',currency:'INR',maximumFractionDigits:0}).format(Number(amount)) : 'Price unavailable';
export const label = value => String(value ?? '—').replaceAll('_',' ').toLowerCase().replace(/^./,c=>c.toUpperCase());
export function imagePath(url) { return typeof url === 'string' && /^\/api\/properties\/\d+\/images\/[A-Za-z0-9._%+-]+$/.test(url) ? url : null; }
