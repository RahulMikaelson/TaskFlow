ALTER TABLE task_table
ADD COLUMN project_id UUID NOT NULL,
ADD CONSTRAINT fk_task_project
FOREIGN KEY (project_id)
REFERENCES project_table(project_id)
ON DELETE CASCADE