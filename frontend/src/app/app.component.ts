import { Component } from '@angular/core';

interface KpiCard {
  label: string;
  value: number;
}

interface CompanyRow {
  company: string;
  client: string;
  code: string;
  email: string;
  status: string;
}

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
  kpis: KpiCard[] = [
    { label: 'Machines', value: 2264 },
    { label: 'Reports', value: 619 },
    { label: 'Employees', value: 31 },
    { label: 'Companies', value: 225 },
    { label: 'Parts', value: 2105 },
  ];

  companies: CompanyRow[] = [
    {
      company: 'Ultratech Cement Ltd (Vikram)',
      client: 'Sameer Patel',
      code: 'ULTRA-VIK-01',
      email: 'vikram@ultratech.com',
      status: 'Active',
    },
    {
      company: 'Adani Ports & SEZ Ltd',
      client: 'Ravi Mehta',
      code: 'ADANI-PORT-07',
      email: 'ports@adani.com',
      status: 'Active',
    },
    {
      company: 'Mythri Infra (Hindalco)',
      client: 'Nisha Rao',
      code: 'MYTH-IND-04',
      email: 'mythri@hindalco.com',
      status: 'Pending',
    },
  ];
}
