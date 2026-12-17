function TaskItem({ task, onToggle, onEdit, onDelete }) {
  return (
    <div className="task-item">
      <input
        type="checkbox"
        checked={task.completed}
        onChange={() => onToggle(task.id)}
      />
      <div className="task-text">
        <h3 className={task.completed ? "done" : ""}>{task.title}</h3>
        {task.description && <p>{task.description}</p>}
      </div>
      <div className="buttons">
        <button onClick={() => onEdit(task)}>Edit</button>
        <button className="danger" onClick={() => onDelete(task.id)}>
          Delete
        </button>
      </div>
    </div>
  );
}

export default TaskItem;
