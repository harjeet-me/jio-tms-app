import { TestBed } from '@angular/core/testing';

import { sampleWithNewData, sampleWithRequiredData } from '../contact-list.test-samples';

import { ContactListFormService } from './contact-list-form.service';

describe('ContactList Form Service', () => {
  let service: ContactListFormService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(ContactListFormService);
  });

  describe('Service methods', () => {
    describe('createContactListFormGroup', () => {
      it('should create a new form with FormControl', () => {
        const formGroup = service.createContactListFormGroup();

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });

      it('passing IContactList should create a new form with FormGroup', () => {
        const formGroup = service.createContactListFormGroup(sampleWithRequiredData);

        expect(formGroup.controls).toEqual(
          expect.objectContaining({
            id: expect.any(Object),
            name: expect.any(Object),
            dynamicData: expect.any(Object),
            auditInfo: expect.any(Object),
            discrim: expect.any(Object),
          }),
        );
      });
    });

    describe('getContactList', () => {
      it('should return NewContactList for default ContactList initial value', () => {
        const formGroup = service.createContactListFormGroup(sampleWithNewData);

        const contactList = service.getContactList(formGroup) as any;

        expect(contactList).toMatchObject(sampleWithNewData);
      });

      it('should return NewContactList for empty ContactList initial value', () => {
        const formGroup = service.createContactListFormGroup();

        const contactList = service.getContactList(formGroup) as any;

        expect(contactList).toMatchObject({});
      });

      it('should return IContactList', () => {
        const formGroup = service.createContactListFormGroup(sampleWithRequiredData);

        const contactList = service.getContactList(formGroup) as any;

        expect(contactList).toMatchObject(sampleWithRequiredData);
      });
    });

    describe('resetForm', () => {
      it('passing IContactList should not enable id FormControl', () => {
        const formGroup = service.createContactListFormGroup();
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, sampleWithRequiredData);

        expect(formGroup.controls.id.disabled).toBe(true);
      });

      it('passing NewContactList should disable id FormControl', () => {
        const formGroup = service.createContactListFormGroup(sampleWithRequiredData);
        expect(formGroup.controls.id.disabled).toBe(true);

        service.resetForm(formGroup, { id: null });

        expect(formGroup.controls.id.disabled).toBe(true);
      });
    });
  });
});
