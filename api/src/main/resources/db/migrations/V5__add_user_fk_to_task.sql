ALTER TABLE task_table
ADD COLUMN user_id UUID,
ADD CONSTRAINT fk_task_user
FOREIGN KEY (user_id)
REFERENCES user_table(user_id)