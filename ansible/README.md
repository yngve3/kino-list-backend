# Ansible

Ansible provisions Docker hosts and deploys the Kinolist Docker Compose stack.

Environments:

- `local`
- `dev`
- `prod`

Install required collections:

```bash
ansible-galaxy collection install -r ansible/requirements.yml
```

Run local deployment:

```bash
ansible-playbook -i ansible/inventories/local/hosts.yml ansible/playbooks/site.yml
```

Run dev/prod deployment with vault:

```bash
ansible-playbook -i ansible/inventories/dev/hosts.yml ansible/playbooks/site.yml --ask-vault-pass
ansible-playbook -i ansible/inventories/prod/hosts.yml ansible/playbooks/site.yml --ask-vault-pass
```
