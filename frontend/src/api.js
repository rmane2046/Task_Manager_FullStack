const BASE_URL = "http://localhost:8080/api/tasks";

// Helper: checks the response and throws an error with the server message
async function handleResponse(response) {
  if (!response.ok) {
    let message = "Request failed";
    try {
      const data = await response.json();
      message = data.message || message;
    } catch (e) {
      // response had no JSON body
    }
    throw new Error(message);
  }
  if (response.status === 204) return null;
  return response.json();
}

export async function getTasks() {
  const response = await fetch(BASE_URL);
  return handleResponse(response);
}

export async function createTask(task) {
  const response = await fetch(BASE_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(task),
  });
  return handleResponse(response);
}

export async function updateTask(id, task) {
  const response = await fetch(`${BASE_URL}/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(task),
  });
  return handleResponse(response);
}

export async function toggleTask(id) {
  const response = await fetch(`${BASE_URL}/${id}/toggle`, { method: "PATCH" });
  return handleResponse(response);
}

export async function deleteTask(id) {
  const response = await fetch(`${BASE_URL}/${id}`, { method: "DELETE" });
  return handleResponse(response);
}
