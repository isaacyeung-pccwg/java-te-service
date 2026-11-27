export type InsightCurrentUser = {
  login: string;
  email: string;
  staff_no: string;
  type: string;
  first_name: string;
  last_name: string;
  nickname: string;
  title: string;
  leave_entitled: number;
  leave_balance: number;
  last_year_balance: number;
  floater_leave: number;
  office_location: string;
  grade: string;
  department: string;
  company: string;
  non_regular: string;
  sex: string;
  payroll_currency: string;
  payroll_currency_text: string;
  department_text: string;
  title_text: string;
  company_name: string;
  vendor_id: string;
  ccc: string;
};

export type QueryParameters = {
  [name: string]: string[];
};

export type IFilterParameters = {
  [name: string]: string | string[] | Date[];
};
