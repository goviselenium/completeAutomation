import { spawnSync } from 'node:child_process';

const supportedEnvs = ['dev', 'uat', 'staging'];
const env = (process.argv[2] || 'dev').toLowerCase();
const extraArgs = process.argv.slice(3);

if (!supportedEnvs.includes(env)) {
  console.error(`Usage: node scripts/run-env.mjs <${supportedEnvs.join('|')}> [playwright args...]`);
  process.exit(1);
}

const result = spawnSync('npx', ['playwright', 'test', ...extraArgs], {
  stdio: 'inherit',
  shell: true,
  env: { ...process.env, TEST_EXECUTION_ENV: env },
});

process.exit(result.status ?? 1);
