# Ansible Deployment

Ansible manages Docker hosts and starts the Kinolist Docker Compose stack.

Inventory layout:

```text
ansible/inventories/local/
ansible/inventories/dev/
ansible/inventories/prod/
```

Playbooks:

```text
ansible/playbooks/site.yml      install Docker and deploy stack
ansible/playbooks/deploy.yml    deploy stack only
ansible/playbooks/migrate.yml   run migrator one-off
```

Install required Ansible collections:

```bash
ansible-galaxy collection install -r ansible/requirements.yml
```

Run local deployment:

```bash
ansible-playbook \
  -i ansible/inventories/local/hosts.yml \
  ansible/playbooks/site.yml
```

The `local` inventory does not install Docker. It assumes Docker Engine and the Compose plugin are already available on the local machine.

Run dev deployment:

```bash
ansible-playbook \
  -i ansible/inventories/dev/hosts.yml \
  ansible/playbooks/site.yml \
  --ask-vault-pass
```

Run prod deployment:

```bash
ansible-playbook \
  -i ansible/inventories/prod/hosts.yml \
  ansible/playbooks/site.yml \
  --ask-vault-pass
```

Run migrations only:

```bash
ansible-playbook \
  -i ansible/inventories/prod/hosts.yml \
  ansible/playbooks/migrate.yml \
  --ask-vault-pass
```

Replica counts are environment variables in `group_vars/kinolist.yml`:

```yaml
kinolist_api_replicas: 2
kinolist_worker_replicas: 2
kinolist_outbox_processor_replicas: 1
```

For `dev` and `prod`, replace placeholder hosts and IP addresses in:

```text
ansible/inventories/dev/hosts.yml
ansible/inventories/prod/hosts.yml
```
