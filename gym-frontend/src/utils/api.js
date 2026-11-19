export async function getJson(url) {
  const res = await fetch(url);
  if (!res.ok) {
    // Spring's ApiExceptionHandler sends { message: "..." }, so show that if present
    const body = await res.json().catch(() => null);
    throw new Error(body?.message ?? `HTTP ${res.status}`);
  }
  return res.json();
}


