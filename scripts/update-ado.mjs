import { spawnSync } from 'node:child_process';

const supportedEnvs = ['dev', 'uat', 'staging'];
const env = (process.argv[2] || 'staging').toLowerCase();

if (!supportedEnvs.includes(env)) {
  console.error(`Usage: node scripts/update-ado.mjs <${supportedEnvs.join('|')}>`);
  process.exit(1);
}

const result = spawnSync('npx', ['playwright', 'test', 'tests/ado_update.spec.ts', '--reporter=list'], {
  stdio: 'inherit',
  shell: true,
  env: {
    ...process.env,
    TEST_EXECUTION_ENV: env,
    UPDATE_TEST_PLAN: 'Yes',
    PIPELINE: 'Yes',
  },
});

process.exit(result.status ?? 1);
