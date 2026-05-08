-- Update procedures table to include deadline field
ALTER TABLE procedures ADD COLUMN IF NOT EXISTS deadline TIMESTAMP;
