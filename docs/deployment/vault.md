# Ansible Vault

Real secrets must be stored in encrypted `vault.yml` files. `vault.example.yml` files are committed as templates.

Example files:

```text
ansible/inventories/local/group_vars/vault.example.yml
ansible/inventories/dev/group_vars/vault.example.yml
ansible/inventories/prod/group_vars/vault.example.yml
```

Create dev vault:

```bash
ansible-vault create ansible/inventories/dev/group_vars/vault.yml
```

Create prod vault:

```bash
ansible-vault create ansible/inventories/prod/group_vars/vault.yml
```

Use this structure:

```yaml
vault_postgres_password: replace-with-real-secret
vault_rabbitmq_password: replace-with-real-secret
vault_jwt_secret: replace-with-real-secret
```

Edit an existing vault:

```bash
ansible-vault edit ansible/inventories/prod/group_vars/vault.yml
```

Run a playbook with vault password prompt:

```bash
ansible-playbook \
  -i ansible/inventories/prod/hosts.yml \
  ansible/playbooks/site.yml \
  --ask-vault-pass
```

Optional local password file:

```bash
printf '%s\n' 'your-vault-password' > ansible/.vault-password
chmod 600 ansible/.vault-password
```

Then run:

```bash
ansible-playbook \
  -i ansible/inventories/prod/hosts.yml \
  ansible/playbooks/site.yml \
  --vault-password-file ansible/.vault-password
```

An encrypted `vault.yml` can be committed if it starts with the Ansible Vault header:

```text
$ANSIBLE_VAULT;
```

Never commit plaintext vault files or `ansible/.vault-password`.
